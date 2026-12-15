package com.jit.core;

import java.nio.file.Path;

public class Repository {
    private final Path workingDirectory;
    private final Path gitDirectory;
    
    public Repository(Path workingDirectory) {
        this.workingDirectory = workingDirectory;
        this.gitDirectory = workingDirectory.resolve(".git");
    }

    public Path getWorkingDirectory(){
        return workingDirectory;
    }

    public Path getGitDirectory(){
        return gitDirectory;
    }

    public Path getObjectsDirectory(){
        return gitDirectory.resolve("objects");
    }

    public Path getRefsDirectory() {
        return gitDirectory.resolve("refs");
    }

    public boolean exists() {
        return gitDirectory.toFile().isDirectory();
    }
}
