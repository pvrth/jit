package com.jit;

class Main{

	public static void main(String[] args){
		if(args.length == 0){
			System.out.println("Usage jit <commands>");
		}

		String command = args[0];

		switch(command){
			
			case "init" -> {
				System.out.println("Init command");
			}

			default -> System.out.println(
					"Unknown Command" + command
				   );
			
		}
	
	}

}
