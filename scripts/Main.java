#!/usr/bin/env bash
jshell -<<MainProgram

Function<Integer, Integer> multFour = n -> n * 4;
Function<Integer, Integer> square = n -> n * n;

record Args(Function<Integer, Integer> func, Integer num) {}
Function<Args, Integer> doThat = args -> args.func().apply(args.num()); 

System.out.println(doThat.apply(new Args(square, 12)));

MainProgram
