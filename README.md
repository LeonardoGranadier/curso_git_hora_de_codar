# Curso Git / Hora de Codar

Repositório de estudos com duas frentes separadas por pasta: uma página web
estática e exercícios em Java.

## Estrutura

```
.
├── .gitignore
├── README.md
├── site/                            # a página web
│   ├── index.html                   # home
│   ├── sobre.html                   # página "Sobre"
│   └── assets/
│       └── css/
│           ├── banner_inicial.css   (banner)
│           ├── home.css
│           ├── rodape.css           (rodapé)
│           └── style.css
└── estudos/                         # exercícios Java (package estudos)
    ├── CriandoScanner.java
    └── TestandoJava.java
```

A raiz tem só duas pastas, uma por assunto. Cada página carrega o CSS por
caminho relativo (`assets/css/...`), então basta abrir `site/index.html` no
navegador ou servir a pasta `site/`.

## O que foi reorganizado

| Antes | Depois |
| --- | --- |
| `index.html`, `sobre.html` na raiz | `site/index.html`, `site/sobre.html` |
| `css/` na raiz | `site/assets/css/` |
| `java/` | `estudos/` (coerente com `package estudos;`) |
| `primeiro_repo/` (site antigo duplicado) | removido |
| `scripts/` (scripts de apoio temporários) | removido |
| `node_modules/` (sem `package.json`) | removido |
| `java/TestandoJava.class` (compilado versionado) | removido do disco |

## Problemas corrigidos

1. **CSS órfão.** As páginas agora têm `<link rel="stylesheet">` apontando para
   `site/assets/css/`, e a classe `.p-home` (definida em `style.css`) é usada no
   markup.
2. **CSS inválido.** `home.css` usava `font-family: 50px` (50px é tamanho, não
   família de fonte) → `font-size: 50px`.
3. **Folhas vazias.** `banner_inicial.css` e `rodape.css` estavam com 0 bytes e
   ganharam as regras de `.banner-inicial`, `.banner-inicial__nav` e `.rodape`,
   que casam com o markup das duas páginas.
4. **Metadados do HTML.** `lang="en"` → `lang="pt-BR"`; `<title>Document</title>`
   → título de verdade; `sobre.html` deixou de ser um `<h1>` solto e virou
   documento completo (`<!DOCTYPE>`, `<head>`, `<footer>`).
5. **Pacote Java colidindo com a JDK.** `package java;` (o mesmo namespace de
   `java.lang`, `java.util`…) → `package estudos;`, e a pasta passou a se chamar
   `estudos/`.
6. **Pastas soltas na raiz.** Eram cinco (`css/`, `java/`, `node_modules/`,
   `primeiro_repo/`, `scripts/`); agora são duas (`site/`, `estudos/`).
7. **Artefato de compilação versionado.** `TestandoJava.class` saiu do disco;
   como ainda está no índice do Git, falta `git rm --cached` (veja abaixo).

## Pendências (exigem o seu terminal)

As ferramentas que usei não alteram o índice do Git, então sobrou isto:

```bash
git rm --cached java/TestandoJava.class   # tirar o .class do repositório
git add -A                                # registrar a nova estrutura
javac -d out estudos/*.java               # conferir que compila
rm -rf out                                # (opcional) limpar a saída
```

Não consigo abrir o `.gitignore` (a ferramenta bloqueia esse tipo de arquivo):
confira se ele lista `*.class` e `out/`.

Também não abri as páginas num navegador — a validação visual fica com você.
