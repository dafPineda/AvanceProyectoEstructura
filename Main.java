import java.util.Scanner;
//Objetos
class Node<E>{
    E dato;
    Node next;
    int prioridad;
    public Node(E dato){
        this.dato = dato;
        this.next = null;
    }
    public Node(E nombre, int prioridad){
        this.dato=nombre;
        this.prioridad=prioridad;
    }

    public void mostrar(){
        System.out.print("Nombre: "+dato+" con "+prioridad);
    }
}
//Tickets !!
class Pilas{//LIFO
    int superficie;
    String[] dato;
    int capacity;
    ListasEnlazadas empleados;

    int rotacion=0;

    public Pilas(int capacity){
        this.capacity = capacity;
        this.dato = new String[capacity];
        this.superficie = -1;
    }
     public boolean isEmpty(){return superficie == -1;}
     public boolean isFull(){return superficie == capacity-1;}

      public void push(ListasEnlazadas empleados, String cliente){
        if(isFull()){
            System.out.println("Limite de tickets alcanzados");
            return;
        }
        if(empleados.isCabezaEmpty()){
            System.out.println("No hay empleados para atender");
            return;
        }
        dato[++superficie] = ("Cliente "+ cliente +" atendido por "+empleados.getName(this.rotacion));
        this.rotacion++;

     }

    public void pop(){
            if(isEmpty()){
                System.out.println("Sin ventas registradas");
                return; //Indicador de error
            }
            System.out.println(dato[superficie--]);
             return;
        }

    public void peek(){//Ultimo ticket
        if(isEmpty()){
            System.out.println("Sin ventas registradas.");
            return;//Error
        }
        System.out.println(dato[superficie]);
        return;
    }

    public void mostrar(){//ver todos lso tickets
        for(int i=superficie; i>=0; i--){
            System.out.println(dato[i]);
        } 
    }


}
//Inventario
class Cola<E>{//FIFO 
    Node frente;
    Node back;
    public Cola(){
        this.frente = null;
        this.back = null;
    }
    
    public void EnCola(E dato){
        Node nuevoNodo = new Node(dato);
        if(back==null){
            frente = back = nuevoNodo;
            return;
        }
        back.next = nuevoNodo; 
        back = nuevoNodo;
        return;
    }

    public void QuitaFrente(){
        if(frente == null){
            System.out.println("Sin inventario...");
            return;
        }
        Node valor = frente;
        System.out.println(valor.dato);
        frente = frente.next;
        if(frente == null){
            back=null;
            System.out.println("Inventario vaciado");
        }
        return;
    }

    public void mostrar(){
        System.out.println("--------Inventario--------");
        if(back == null){
            System.out.println("Inventario vacio");
            return;
        }
        Node lista = frente;
        System.out.println("-------------------------");
        while(lista != null){
            System.out.println("|\t"+lista.dato+"\t\t|");
            lista = lista.next;
        }
        System.out.println("-------------------------");
        return;
    }
}
//clientes
class Monticulo{//Colas Priorizadas
    Node clientes[];
    int size;


    public Monticulo(){
        this.clientes = new Node[50];
        this.size = 0;
    }
//Si esta lleno o vario
    public boolean vacio(){return size==0;}
    public boolean lleno(){return size==clientes.length-1;}
//decimos la posicion de los hijos
    public int setPapa(int posicion){return posicion / 2;}
    public int setHijoDer(int qnPapa){return (2*qnPapa+1);}
    public int setHijoIzq(int qnPapa){return (2*qnPapa);}
//Juntamos a hijos y fathers
    public boolean hayHijoIzq(int Papa){return setHijoIzq(Papa) <= this.size;}
    public boolean hayHijoDer(int Papa){return setHijoDer(Papa) <= this.size;}
//cambiar al papa por los hijos
    public void bajarPapa(int indexPapa){
        if(hayHijoIzq(indexPapa)){
            int hermanoIzq = setHijoIzq(indexPapa);
            if(clientes[hermanoIzq].prioridad < clientes[indexPapa].prioridad){
                Node nombrePapa = clientes[indexPapa];
                Node nombreIzq = clientes[setHijoIzq(indexPapa)];
//Cambiamos los lugares
                clientes[hermanoIzq] = nombrePapa;
                clientes[indexPapa] = nombreIzq;
                if(hayHijoDer(indexPapa)){cambiarHermanos(indexPapa);}
                return;
            }
            if(hayHijoDer(indexPapa)){
                int hermanoDer = setHijoDer(indexPapa);
                if(clientes[hermanoDer].prioridad < clientes[indexPapa].prioridad){
                    Node nombrePapa = clientes[indexPapa];
                    Node nombreDer = clientes[hermanoDer];
                    clientes[indexPapa] = nombreDer;
                    clientes[hermanoDer] = nombrePapa;
                    cambiarHermanos(indexPapa);
                    return;
                }
            }
        }
    }
    //Cambiar hermanos
    public void cambiarHermanos(int indexPapa){
        int hermanoIzq = setHijoIzq(indexPapa);
        int hermanoDer = setHijoDer(indexPapa);
        if(clientes[hermanoIzq].prioridad > clientes[hermanoDer].prioridad){
            Node nombreDer = clientes[hermanoDer];
            Node nombreIzq = clientes[hermanoIzq];
            clientes[hermanoDer] = nombreIzq;
            clientes[hermanoIzq]= nombreDer;
            return;
        }
        return; 
    }
//Mover un numero hasta arriba
    public void flotar(int indexNuevoCliente){
        int indexPapa = setPapa(indexNuevoCliente);
        bajarPapa(indexPapa);
        if(size>2){
            for(int i = 2; i<size; i++){
                bajarPapa(setPapa(i));
            }
        }
    }
//Movieminentos basicos
    public void nuevoCliente(String nombre, int articulos){
        if(lleno()){System.out.println("Fila demasiado larga"); return;}
        //Creamos nuevo nodo
        Node nuevoCliente = new Node(nombre, articulos);
        //Agregamos al cliente en el index 1 si no hay clientes
        if(size == 0){
            clientes[++size]=nuevoCliente;
            System.out.println("Primer cliente a la fila\n");
            return;
        }
        //Agregamos cliente
        clientes[++size] = nuevoCliente;
        flotar(size);
    }
    public void mostrar(){
        if(size == 0){
            System.out.println("Vacio...");
        }
        for(int i = 1; i<=size; i++){
            System.out.println(clientes[i].dato+" tiene "+clientes[i].prioridad+" articulos;");
        }
    }
}
//Empleados
class ListasEnlazadas<E>{//Lista enlazada circular
    Node cabeza;
    Node cola;
    public ListasEnlazadas(){
        this.cabeza=null;
        this.cola=null;
    }
    public void push(String nombre){
        if(cola==null){
            Node empleadoNuevo=new Node(nombre);
            this.cabeza=this.cola=empleadoNuevo;
            empleadoNuevo.next = cabeza;
            System.out.println("Empleado contratado");
            return;
        }
        Node empleadoNuevo = new Node(nombre);
        cola.next=empleadoNuevo;
        cola = empleadoNuevo;
        empleadoNuevo.next=cabeza;
        System.out.println("Empleado contratado");
    }
    public void EliminarPrimero(){
        if(isCabezaEmpty()){System.out.println("Sin empleados");return;}
        cabeza = cabeza.next;
        cola.next = cabeza;
        System.out.println("Despedido el primer empleado");
    }
    public void EliminarUltimoo(){
        if(isCabezaEmpty()){System.out.println("Sin empleados");return;}
        Node temporal = cabeza;
        while(temporal.next != cola){
            temporal = temporal.next;
        }
        cola = temporal;
        cola.next = cabeza;
        System.out.println("Despedido el ultimo empleado");
    }
    public void buscar(E nombre){
        if(isCabezaEmpty()){System.out.println("Sin empleados");return;}
        Node temporal = cabeza;
        do{
            if(temporal.dato.equals(nombre)){
                temporal=temporal.next;
                System.out.println("El siguiente empleado despues de "+nombre+" es "+temporal.dato);
                return;
            }
            temporal = temporal.next;
            //System.out.println("entro y checo a "+temporal.dato);
        }while(temporal!=cabeza);
        System.out.println("No se encontro a este empleado");
        return;
    }
    public void mostrar(){
        System.out.println("\n===Nombres y orden de empleados==\n");
        if(isCabezaEmpty()){System.out.println("Sin empleados");return;}
        Node temporal = cabeza;
        do{
            System.out.print(temporal.dato+" -> ");
            temporal=temporal.next;
        }while(temporal!=cabeza);
        System.out.println("¬");
    }
    public String getName(int rotacion){
        int iteracion = 0;
        Node temp = cabeza;
        do{
            temp = temp.next;
            iteracion++;
        }while(iteracion < rotacion);
        return temp.dato.toString();
    }
    public boolean isCabezaEmpty(){
        return cabeza == null;
    }
}
//Main
class Main{
    public static void main(String[] args){
        Scanner read = new Scanner(System.in);
        //Crear objetos
        Cola inventario = new Cola();
        //Fila de los clientes
        Monticulo fila = new Monticulo();
        //Lista de empleados
        ListasEnlazadas empleados = new ListasEnlazadas();
        //tiquets
        Pilas tickets = new Pilas(50);
        //menu
        boolean menuPrincipal = true;
        while(menuPrincipal){
            System.out.println("\n\n===Ferreteria Luca's Son=== \n"+
                            "1. Inventario.\n"+
                            "2. Cliente en fila\n"+
                            "3. Empleados\n"+
                            "4. Imprimir ticket\n"+
                            "5. Salir\n");
            int menu = read.nextInt(); read.nextLine();
            switch(menu){
                case 1:
                    System.out.println("\n====INVENTARIO===\n"+
                                        "1. Agregar articulo.\n"+
                                        "2. Sacar articulo\n"+
                                        "3. Ver articulos \n");
                    int menuInventario = read.nextInt(); read.nextLine();
                    switch (menuInventario) {
                        case 1:
                            System.out.print("Ingrese lo que quiere agregar:\n=>");
                            String articulo = read.nextLine();
                            inventario.EnCola(articulo);
                            System.out.println("---Articulo agregado");
                            
                            break;
                        case 2:
                            System.out.println("Se botara el articulo viejo");
                            System.out.print("Tirando: ");
                            inventario.QuitaFrente();
                            break;

                        case 3:
                            inventario.mostrar();
                            break;

                        default:
                            System.out.println("Dato invalido");
                            break;
                    }  
                    break;
                case 2:
                    System.out.println("\n===CLIENTES===\n"+
                                        "1. Se formo un cliente\n"+
                                        "2. Ver la fila");
                    int menuCliente = read.nextInt(); read.nextLine();
                    switch(menuCliente){
                        case 1:
                            System.out.print("Si se ha formado un cliente, ingrese su nombre:\n=>");
                            String nombre = read.nextLine();
                            System.out.print("Cantidad de articulos que comprara:\n=>" ); 
                            int articulos = read.nextInt(); read.nextLine();
                            fila.nuevoCliente(nombre, articulos);
                            tickets.push(empleados, nombre);
                            break;
                        case 2:
                            System.out.println("===Clientes===");
                            fila.mostrar();
                    }
                    break;
                case 3:
                   System.out.print("\n===EMPLEADOS===\n"+
                                        "1. Contratar empleado\n"+
                                        "2. Despedir primer empleado\n"+
                                        "3. Despedir ultimo empleado\n"+
                                        "4. Ver todos los empleados\n"+
                                        "5. Empleado siguiente\n"+
                                        "=>");
                    int menuEmpleado = read.nextInt(); read.nextLine();
                    switch (menuEmpleado) {
                        case 1:
                            System.out.print("Ingrese el nombre del empleado: \n=>>");
                            String nombre = read.nextLine();
                            empleados.push(nombre);
                            break;
                        case 2:
                            empleados.EliminarPrimero();
                            break;
                        case 3:
                            empleados.EliminarUltimoo();
                            break;
                        case 4:
                            empleados.mostrar();
                            break;
                        case 5:
                            System.out.print("Ingrese el nombre de un empleado: \n=>>");
                            nombre=read.nextLine();
                            empleados.buscar(nombre);
                            break;
                        default:
                            System.out.println("Opcion invalida");
                            break;
                    }
                    break;
                case 4:
                    System.out.println("\n===TICKETS===\n"+
                                    "1. Imprimir ultimo ticket.\n"+
                                    "2. Eliminar ticket.\n"+
                                    "3. Imprimir todos los tickets");
                    int menuTickets = read.nextInt();read.nextLine();
                    switch (menuTickets) {
                        case 1:
                            System.out.print("Ultimo cliente \n=>");
                            tickets.peek();
                            break;
                        case 2:
                            System.out.println("===Eliminar el ultimo ticket===");
                            tickets.pop();
                            break;
                        case 3:
                            System.out.println("\n===TICKETS===");
                            tickets.mostrar();
                            break;
                        default:
                            System.out.println("opcion invalida");
                            break;
                    }
                    break;
                case 5:
                    System.out.println("Saliendo");
                    menuPrincipal = false;
                    break;
                default:
                    System.out.println("Dato invalido");
                    break;
            }
            }
            

    }
}