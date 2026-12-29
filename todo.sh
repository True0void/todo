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
    todo=$2
    if [ -z "$todo" ]; then
        read -r -p "Enter your todo for today : " todo
    fi
    echo $todo >> $FILE
    cat -n "$FILE"
    ;;
    --sup)
    cat -n $FILE
    read -r -p "Which line do you want to delete : " ligne
    sed -i "${ligne}d" "$FILE"
    ;;
    --show)
    if [ ! -s $FILE ]; then
        echo "the file is empty, fill it with --add"

    else
        cat -n $FILE
    fi
    ;;
    --for)
        echo "todo list reset !"
        read -r -p "Are you sure? type yes if you are sure to erase the todo-list : " choice
        case $choice in
            yes|y|YES|Y)
            > $FILE
            ;;
        esac
        ;;
    --help)
        echo "...."
        ;;
    --done)
        cat -n $FILE
        read -r -p "Enter the task you finish : " task
        sed -i "${ligne}s/^/[x] /" "$FILE"
        ;;


esac
case $* in
    --clear)
    clear
    ;;
esac
