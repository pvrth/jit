package com.jit.commands;

import java.io.IOException;
import java.nio.file.Path;

import com.jit.core.Repository;
import com.jit.core.RepositoryInitializer;

public class InitCommand {
    public void execute(){
        try{
            Path currentDirectory = Path.of(
                System.getProperty("user.dir")
            );

            RepositoryInitializer initializer = new RepositoryInitializer();
            Repository repository = initializer.initialize(currentDirectory);

          
                
            System.out.println(
                "Initializing an empty JIT repository"
                + repository.getGitDirectory()
            );
          
        }  catch (IOException e) {
            
                    e.printStackTrace();
                    
        }
    }
}
