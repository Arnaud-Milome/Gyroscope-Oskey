#include "native-lib.h"
#include "controller.h"
#include "modeleHardware.h"

//allumage d'une led
void allumage(int transmis, int laa, int le1, int le2){
    if (transmis==laa){
        CommandeGPIO(laa,1);
        CommandeGPIO(le1,0);
        CommandeGPIO(le2,0);
    }
}

//extinction de toutes les led
void eteint(int le1, int le2, int le3){
    CommandeGPIO(le1,0);
    CommandeGPIO(le2,0);
    CommandeGPIO(le3,0);
}
