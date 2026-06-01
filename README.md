Nome: Luis Eduardo Brescansin Canal
RA: 1137999

### 1) Qual a vantagem de utilizar uma única classe genérica Fila em vez de criar classes específicas?
Essa única classe evita duplicação de código e permite utilizar a mesma implementação para diferentes tipos, desde clientes até chamados e pedidos.

### 2) Como os tipos genéricos contribuem para o conceito de Type Safety?
Eles garantem que apenas objetos do tipo correto sejam armazenados e recuperados, detectando erros de tipo em tempo de compilação em vez de tempo de execução.

### 3) O que aconteceria se a implementação utilizasse `ArrayList<object>` em vez de `ArrayList`?
A fila perderia segurança de tipos e aceitaria qualquer objeto, aumentando o risco de erros de classe ao recuperar elementos.

