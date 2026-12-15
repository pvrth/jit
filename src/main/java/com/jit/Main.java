package com.jit;

import com.jit.commands.InitCommand;

public class Main{

	public static void main(String[] args){
		if(args.length == 0){
			System.out.println("Usage jit <commands>");
			return;
		}

		String command = args[0];
			switch(command){

				case "init" -> {
					InitCommand initCommand = new InitCommand();
					initCommand.execute();
				}

				default -> System.out.println(
						"Unknown Command" + command
				   	);
			}

	}

}
