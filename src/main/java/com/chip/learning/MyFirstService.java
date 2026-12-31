package com.chip.learning;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class MyFirstService {
    @Autowired
    @Qualifier("myThirdClass")
    private MyFirstClass myClass;

//    public MyFirstService(
//           @Qualifier("mySecondClass") MyFirstClass myClass
//    ) {
//        this.myClass = myClass;
//    }
    public String tellAStory() {
        return myClass.sayHello();
    }

}
