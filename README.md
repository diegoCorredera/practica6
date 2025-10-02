## Programación orientada a objetos en java 

Utilizamos la clase ```BankAccount``` para ilustrar las diferencias que hay en java entre tipos básicos en cuanto a su comportamiento en el paso de parámetros y los valores de retorno.

El diagrama del código inicial es el siguiente:

 ![Diagrama de clases inicial](/etc/images/basicBankAccount.jpg)

### Paso de parámetros y valores de retorno

En java hay que distinguir entre los tipos de datos primitivos o básicos y los no básicos. Las variables de tipos de datos primitivos almacenan valores literales mientras que las variables de tipos no básicos almacenan direcciones de memoria.

Ilustraremos esta diferencia utilizando la clase ```BankAccount``` observando las implicaciones del uso de ambos tipos de datos.

#### Caso 1 - Tipo de datos primitivo: ```int balance```

El método ```getBalance``` devuelve una copia del valor que almacena el atributo ```balance```. La operación es segura.

#### Caso 2 - Tipo de datos no primitivo: ```Person owner```

El constructor de la clase ```BankAccount``` se queda con una copia del valor que almacena el parámetro ```owner```, es decir, guarda en su atributo una copia de una dirección de memoria recibida como parámetro. La operación no es segura ya que a partir de ese momento, el ```owner``` de la cuenta es conocido desde fuera de la clase ```BankAccount```.

### Depuración - BlueJ

Se pide ejecutar ```MainBank``` y ```MainBankProblem``` en modo depuración a partir de la primera línea del método ```main``` de cada uno de ellos, observando el contenido de variables y objetos en cada ```step```. Para ello se seguirá el guión que aparece en el archivo ```P-BlueJ.pdf``` dentro de 

### Ejercicio - Visual Studio

Se pide modificar el código para que el paso de parámetros (constructor de la clase ```BankAccount```) utilice una copia del objeto de tipo ```Person``` en lugar del recibido.

