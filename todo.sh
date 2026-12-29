#!/bin/bash

FILE=file.txt

menu(){
    cat << 'm'
    __...--~~~~~-._   _.-~~~~~--...__
  //               `V'               \\
 //                 |                 \\
//__...--~~~~~~-._  |  _.-~~~~~~--...__\\
//__.....----~~~~._\ | /_.~~~~----.....__\\
====================\\|//====================
                  `---`

m


}

menu
case $1 in
    --add)
    read -r -p "Entre ta todo de la journé : " todo

    echo $todo >> $FILE
    cat -n "$FILE"
    ;;
    --sup)
    cat -n $FILE
    read -r -p "Quelle ligne tu veux sup : " ligne
    sed -i "${ligne}d" "$FILE"
    ;;
    --show)
    cat -n $FILE
esac
case $* in
    --clear)
    clear
    ;;
esac
