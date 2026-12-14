package com.jit;

import com.jit.commands.InitCommand;

import java.io.IOException;

public class Main{

	public static void main(String[] args){
		if(args.length == 0){
			System.out.println("Usage jit <commands>");
		}

		String command = args[0];
		try{
			switch(command){

				case "init" -> {
					System.out.println("Init command");
				}

				default -> System.out.println(
						"Unknown Command" + command
				   	);
			}

		} catch(IOException e){
			System.err.println("JIT Error : " + e.getMessage());
		}
	}

}
