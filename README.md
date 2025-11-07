# FileProcessor Java (PT-BR) - Arquitetura Hexagonal

Projeto refatorado para corrigir problemas do `FileProcessor` original, usando Arquitetura Hexagonal (Ports & Adapters).
Pacote raiz: `com.exemplo.processadordearquivo`.

## Como rodar

Pré-requisitos: Java 21 e Maven.

Executar testes:
```
mvn clean test
```

Executar a aplicação (usa `data.txt` por padrão, ou passe o caminho como argumento):
```
mvn -q compile exec:java -Dexec.mainClass="com.exemplo.processadordearquivo.Main" -Dexec.args="data.txt"
```

## O que foi corrigido

- Lista compartilhada estática e não thread-safe -> repositório em memória com `CopyOnWriteArrayList`.
- `BufferedReader` aberto sem garantia de fechamento -> stream com `onClose()` que fecha o reader.
- Lógica misturada com infraestrutura -> separação em `dominio`, `ports`, `adapters`, `aplicacao`.
- Falta de espera pelo término das tasks -> `executor.shutdown()` + espera pelo término.
- Instanciações diretas na `Main` removidas -> injeção manual via `ConfiguracaoAplicacao`.
- Testes adicionados para garantir comportamento e concorrência básica.

## Estrutura

- `core/dominio/` — entidades
- `core/ports/` — interfaces (contratos)
- `adapters/arquivo` — leitura de arquivos
- `adapters/memoria` — repositório em memória (thread-safe)
- `core/usecase/` — caso de uso e configuração
- `Main.java` — ponto de entrada

