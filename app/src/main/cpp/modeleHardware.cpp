#include "controller.h"
#include "native-lib.h"
#include <cstdlib>
#include <cstdio>

//déclaration led
int ledrouge = 5;
int ledjaune = 4;
int ledblanc = 2;

//commande pour gérer les pin de manière hardware
void CommandeGPIO(int pin, int val){
    char commande[40];
    sprintf(commande, "/system/bin/gpio write %d %d", pin, val);
    system(commande);
}
