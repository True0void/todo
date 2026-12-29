#!/bin/bash

FILE=file.txt

menu(){
    cat << 'm'
    __...--~~~~~-._   _.-~~~~~--...__
  //               `V'               \\
 //      To         |        Do       \\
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
    if [ ! -s $FILE ]; then
        echo "le fichier est vide remplie le avec --add"

    else
        cat -n $FILE
    fi
    ;;
    --for)
        echo "todo list reset !"
        read -r -p "Are you sure? tap yes if you are sure to erase the todo-list : " choice
        case $choice in
            yes|y|YES|Y)
            > $FILE
            ;;
        esac
    ;;
esac
case $* in
    --clear)
    clear
    ;;
esac
