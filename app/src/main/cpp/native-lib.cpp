#include "native-lib.h"
#include "controller.h"
#include "modeleHardware.h"
#include <string.h>
#include "jni.h"

extern "C"
JNIEXPORT void JNICALL
Java_com_example_gyro_Transfert_00024Companion_envoiValBouton( JNIEnv* env,jobject thiz, jint t ){

    //déclaration des led
    int b1 = 5;
    int b2 = 4;
    int b3 = 2;

    //gestion de l'allumage
    if (t==5){
        allumage(t,b1,b2,b3);
    }
    else if (t==4){
        allumage(t,b2,b1,b3);
    }
    else if (t==2){
        allumage(t,b3,b2,b1);
    }
    else {
        eteint(b1,b2,b3);
    }
}




