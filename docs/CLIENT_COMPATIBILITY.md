# Pesquisa de compatibilidade do cliente multiplayer

## Objetivo e decisão atual

O SAMP SHAY terá interface própria e utilizará um cliente multiplayer existente, em vez de implementar sozinho o motor do GTA e o protocolo SA-MP.

**Versão de referência: GTA: San Andreas Android 2.10.** É a versão documentada por um dos clientes examinados. Isso não confirma que o aparelho do usuário já tenha essa versão instalada ou que todo servidor Android aceite qualquer instalação 2.10.

## Auditoria dos clientes encontrados

### kuzia15/SAMP-Mobile — GTA-2.10

- Repositório: https://github.com/kuzia15/SAMP-Mobile/tree/GTA-2.10
- A branch GTA-2.10 declara suporte a ARM32 e ARM64.
- O manifesto declara package ID `com.samp.mobile` e Activity de entrada `com.samp.mobile.game.SAMP`.
- O manifesto só declara o filtro LAUNCHER na Activity de jogo; não foi encontrada uma API/intent pública para encaminhar IP, porta ou nickname a partir do SAMP SHAY.
- O manifesto solicita várias permissões amplas, incluindo `RECORD_AUDIO`, `MANAGE_EXTERNAL_STORAGE`, `REQUEST_INSTALL_PACKAGES` e permissões antigas de armazenamento. O SAMP SHAY não solicitará microfone nem implementará voz; não podemos remover permissões de um APK de terceiros sem reconstruir e auditar o cliente.
- O build.gradle contém credenciais de assinatura de teste hard-coded. Não usar nem reutilizar essa chave ou credenciais.
- O repositório não declara uma licença open-source reconhecida no metadado GitHub e o README limita o uso a pesquisa/educação. **Não copiar, modificar, redistribuir ou incorporar o código/APK sem autorização e esclarecimento formal da licença.**
- Conclusão: referência técnica útil para estudar compatibilidade 2.10, mas não é um candidato aprovado para integração/redistribuição.

### XiaoNiaoa/samp-mobile

- Repositório: https://github.com/XiaoNiaoa/samp-mobile
- A página pública indexada atualmente identifica o projeto como cliente SA-MP para GTA Android 2.10, com launcher Java, biblioteca nativa C++ `libSAMPMOBILE.so` e builds ARM64/ARM32.
- A mesma página lista `LICENSE`, `NOTICE` e `third_party/licenses`, e declara GPL-3.0 para o código original e modificado. Isso é um sinal positivo de transparência de licença, mas ainda não equivale a uma auditoria do texto integral da licença, dos avisos e das dependências.
- O README indexado descreve o uso de arquivos GTA 2.10 fornecidos pelo próprio usuário e modos de build que podem empacotar dados proprietários do GTA. Esses APKs/pacotes com dados proprietários não devem ser redistribuídos.
- Na consulta direta feita para esta revisão, a API e a página do GitHub responderam 404. Assim, não foi possível conferir os arquivos do projeto, confirmar o conteúdo de `LICENSE`/ `NOTICE`, examinar o manifesto ou verificar se existe uma intent/API pública para receber IP, porta e nickname.
- Conclusão: é o candidato mais promissor encontrado até agora em relação à versão 2.10 e à declaração de licença, mas permanece **em avaliação**. Não copiar nem incorporar código até conseguir auditar os arquivos reais, os avisos e as dependências, e confirmar a compatibilidade jurídica da integração.

### SA-MP-Android/App

- Repositório: https://github.com/SA-MP-Android/App
- README descreve um cliente completo com launcher, overlays e suporte ARM32/ARM64. As releases incluem APKs, mas o README não documenta especificamente compatibilidade com GTA Android 2.10.
- O metadado GitHub não declara uma licença. A listagem de arquivos consultada apresenta README e imagens, sem código-fonte de integração para auditar.
- Conclusão: não copiar nem incorporar; versão do GTA e licença permanecem sem confirmação.

## Arquitetura pretendida para o SAMP SHAY

1. Manter o SAMP SHAY como launcher independente, com interface própria e dados locais.
2. Preferir detectar e abrir um cliente multiplayer separado, apenas se a instalação e o mecanismo de inicialização forem públicos e documentados.
3. Não assumir que abrir o app externo permitirá enviar servidor, porta ou nickname. Sem intent/API pública, o usuário teria de selecionar/conectar ao servidor dentro do cliente.
4. Não copiar código nativo, bibliotecas ou assets de terceiros até concluir auditoria da licença, dos avisos de copyright e das dependências.
5. Não incluir APK, OBB, bibliotecas proprietárias ou dados do GTA no repositório.
6. Não distribuir arquivos do jogo; o usuário deve fornecer uma instalação legítima.
7. Não apresentar a lista de servidores ou o botão de conexão do SAMP SHAY como funcionais até existir uma integração real e testada.
8. Não solicitar permissão de microfone nem implementar chat de voz no SAMP SHAY.

## Validações antes da integração

- Encontrar um cliente com licença clara e código-fonte acessível, ou autorização explícita para a forma de uso pretendida.
- Confirmar a versão exata do pacote GTA Android 2.10 e se o cliente exige arquivos/runtime extraídos da cópia do usuário.
- Confirmar ABI do aparelho (armeabi-v7a ou arm64-v8a), versão Android e memória disponível.
- Identificar package ID, Activity de entrada e se existe API/intent pública para abrir o cliente e encaminhar um servidor. Não adivinhar esses identificadores.
- Fazer um teste de inicialização offline antes de testar conexão a servidor.
- Validar conexão, sincronização, chat de texto, veículos, diálogos e objetos em um servidor de teste autorizado.
- Verificar permissões solicitadas pelo cliente escolhido. O SAMP SHAY não precisa implementar voz; permissões do cliente externo não devem ser atribuídas ao nosso app.

## Status

GTA Android 2.10 permanece como referência de desenvolvimento. **Ainda não há cliente aprovado para integração.** O XiaoNiaoa/samp-mobile passou a ser o candidato mais promissor pela declaração pública de GPL-3.0 e suporte 2.10, mas o acesso direto ainda falha e não foi possível auditar os arquivos de licença, dependências, manifesto ou API de inicialização. O kuzia15/SAMP-Mobile continua apenas como referência técnica de 2.10, sem aprovação para adoção. O SAMP SHAY continua sendo a fundação do launcher, sem conexão multiplayer funcional.
