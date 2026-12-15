package com.jit.core;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class RepositoryInitializer {
    public Repository initialize(Path workingDirectory)
        throws IOException {
            Path gitDirectory = workingDirectory.resolve(".git");

            // A check if repo exists or not
            if(Files.exists(gitDirectory)) {
                throw new IOException("A Repository already exists at " + gitDirectory);
            }

            // create main .git directory
            Files.createDirectories(gitDirectory);
            
            // create object storage
            Files.createDirectories(gitDirectory.resolve("objects"));

            //create refs/heads directories
            Files.createDirectories(gitDirectory.resolve("refs/heads"));

            // create tags
            Files.createDirectories(gitDirectory.resolve("refs/tags"));

            String config = """
                    repositoryformatversion = 0
                    filemode = true
                    bare = false
                    logallrefupdates = true
                    """;


            //Initialize HEAD
            Files.writeString(
                gitDirectory.resolve("config"),
                config
            );

            //Initialize repository Description 
            Files.writeString(gitDirectory.resolve("description"),"Unnamed JIT Repository\n");
            
            return new Repository(workingDirectory);
        }


}
