package com.dev.iqtds.services;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dev.iqtds.models.ClaimSearchModel;
import com.dev.iqtds.repositories.ClaimSearchRepository;

@Service
public class ClaimSearchAsync {
	
	@Autowired
	ClaimSearchRepository claimSearchRepository;

	public ClaimSearchModel processClaimSearch(ClaimSearchModel input) {
		input.setStatus("Progressing");
		claimSearchRepository.saveAndFlush(input);
		
		long count=0;
		try {
            File[] files = new File(input.getFilePath()).listFiles();
            System.out.println("files: " + files);
            if (files != null) {
                for (File file : files) {
                    Path path = Paths.get(file.toURI());
                    System.out.println(path);
                    List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8); 

                    for (String line : lines) {
                        String cleaned = line.trim();
                        String claimIdStr = String.valueOf(input.getClaimId());

                        if (cleaned.equals(claimIdStr)) {
                            count++;
                        }
                    }
                }
            }
			input.setCount(count);
			input.setStatus("completed");
		}catch(Exception e) {
			input.setStatus("error");
		}
		claimSearchRepository.saveAndFlush(input);
		return input;
	}

}
