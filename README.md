# Global Solution - Estrutura de Dados (Dynamic Programming)

## Integração de Estruturas de Dados
Este projeto integra implementações manuais de estruturas de dados fundamentais ao domínio de Upskilling/Reskilling, conforme solicitado.

---

## Análise de Complexidade Assintótica (Big O)

Abaixo apresentamos a análise de complexidade dos principais métodos implementados nas novas estruturas.

### 1. Pilha (Stack) - Implementada em `PilhaHistorico`
Utilizada para controlar o histórico de navegação do Trabalhador.

* **Método `push(item)`**: **O(1)** (Constante)
    * **Justificativa:** A inserção ocorre no topo da pilha usando indexação direta de array (`elementos[topo]`), sem necessidade de percorrer a estrutura.
* **Método `pop()`**: **O(1)** (Constante)
    * **Justificativa:** A remoção também ocorre no topo via índice, sendo uma operação direta independente do tamanho da pilha.

### 2. Fila (Queue) - Implementada em `FilaDuvidas`
Utilizada para o Instrutor gerenciar a ordem de atendimento de dúvidas (FIFO).

* **Método `adicionarDuvida(item)`**: **O(1)** (Constante)
    * **Justificativa:** O cálculo do índice final (`fim`) é aritmético simples. Não há laços de repetição.
* **Método `atenderDuvida()`**: **O(1)** (Constante)
    * **Justificativa:** A remoção é feita pelo índice de `inicio`, apenas incrementando o ponteiro.

### 3. Lista Ligada (Linked List) - Implementada em `Curso`
Utilizada para encadear os Módulos de um curso sequencialmente.

* **Método `adicionarModulo(modulo)`**: **O(n)** (Linear)
    * **Justificativa:** Como a implementação não mantém um ponteiro para a "cauda" (tail), é necessário percorrer todos os `n` nós da lista (começando do `head`) até encontrar o último nó (`next == null`) para realizar a inserção.
* **Método `listarModulos()`**: **O(n)** (Linear)
    * **Justificativa:** É necessário percorrer (visitar) cada um dos `n` nós da lista para imprimir seu conteúdo.

### 4. Array Dinâmico - Implementado em `TrilhaAprendizagem`
Utilizado para armazenar cursos com redimensionamento manual.

* **Método `adicionarCurso(curso)` (Caso Médio)**: **O(1)** (Constante)
    * **Justificativa:** Enquanto há espaço no vetor, a inserção é feita por indexação direta.
* **Método `adicionarCurso(curso)` (Pior Caso)**: **O(n)** (Linear)
    * **Justificativa:** Quando o array está cheio, o método `redimensionarArray()` é acionado. Ele precisa criar um novo vetor com o dobro do tamanho e **copiar todos os `n` elementos** do vetor antigo para o novo, caracterizando complexidade linear.

---
**Desenvolvido por:**
* Gabriel Machado Belardino - RM: 550121
* Gustavo Pandolfo Meroni - RM: 560271