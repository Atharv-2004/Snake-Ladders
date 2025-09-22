package com.snakeandladders;

public interface Entity {
    
    int getStart();
    
    int getEnd();
    
    int apply(int position);
}
