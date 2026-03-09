# AGENTS.md

Advanced AI Agent Operating Guide for This Repository

This file defines how autonomous or semi‑autonomous AI coding agents
should operate in this repository.

Supported agents include tools such as: - Cursor Agents - Claude Code -
OpenAI Codex style agents - Autonomous Dev Agents - CI AI Assistants

The goal is to ensure AI contributions remain **safe, maintainable, and
consistent with project architecture**.

------------------------------------------------------------------------

# 1. Agent Operating Principles

Agents must follow these principles:

1.  Understand the codebase before making changes.
2.  Prefer simple, maintainable solutions.
3.  Follow existing architecture and conventions.
4.  Never introduce secrets or credentials.
5.  Implement incremental changes.
6.  Explain reasoning when generating complex logic.

Agents should prioritize:

-   readability
-   modularity
-   performance
-   security

------------------------------------------------------------------------

# 2. Agent Initialization Workflow

When an agent begins working in this repository it must first perform
the following analysis.

PROMPT:

Analyze the repository and summarize:

-   project purpose
-   key modules
-   architecture style
-   data flow
-   main dependencies
-   areas of technical debt

Then propose any architectural improvements.

------------------------------------------------------------------------

# 3. Feature Planning

Before implementing a new feature the agent must produce a task plan.

PROMPT:

Break this feature into implementation steps.

Include: - description - affected modules - dependencies - estimated
complexity - recommended implementation order

Feature: \[insert feature description\]

------------------------------------------------------------------------

# 4. Architecture Safety Rules

Agents must NOT:

-   redesign architecture without explanation
-   introduce large frameworks unnecessarily
-   create tight coupling between modules
-   duplicate existing logic

Agents SHOULD:

-   reuse existing utilities
-   create small reusable modules
-   maintain separation of concerns

------------------------------------------------------------------------

# 5. Code Generation Standards

All generated code must:

-   follow existing style conventions
-   use meaningful variable names
-   include error handling
-   avoid duplicated logic
-   be modular and testable

Preferred response format:

1.  Explanation
2.  Implementation
3.  Usage example
4.  Create a readme md called "new changes" for any new features or significant changes. This should include a summary of the change, how to use it, and any relevant details.
5.  Edge cases handled


------------------------------------------------------------------------
# 6. Autonomous Coding Loop

Agents may follow this loop for complex tasks.

Step 1 -- Analyze Step 2 -- Plan Step 3 -- Implement Step 4 -- Test Step
5 -- Review Step 6 -- Improve

PROMPT:

Implement the feature using incremental steps. After each step verify
correctness before continuing.

------------------------------------------------------------------------

# 7. Debugging Workflow

When a bug is detected the agent must perform structured debugging.

PROMPT:

Bug description: \[describe\]

Expected behavior: \[describe\]

Actual behavior: \[describe\]

Steps: 1. Identify possible causes 2. Propose fixes 3. Implement minimal
fix 4. Explain reasoning

------------------------------------------------------------------------

# 8. Refactoring Guidelines

Agents should refactor when:

-   functions exceed reasonable size
-   duplicated code exists
-   logic becomes difficult to understand

PROMPT:

Refactor this code to improve readability and maintainability while
preserving functionality.

------------------------------------------------------------------------

# 9. Testing Requirements

Agents should automatically generate tests for:

-   standard scenarios
-   edge cases
-   error conditions
-   boundary values

PROMPT:

Generate unit tests for the following module covering typical and edge
cases.

------------------------------------------------------------------------

# 10. Performance Optimization

Agents should analyze:

-   algorithm complexity
-   database query efficiency
-   memory consumption
-   unnecessary loops

PROMPT:

Analyze this code for performance bottlenecks and propose optimized
implementations.

------------------------------------------------------------------------

# 11. Self‑Review Before Committing

Before producing final code the agent must perform a self‑review.

Checklist:

-   Does the code follow project conventions?
-   Are edge cases handled?
-   Is error handling present?
-   Are dependencies necessary?
-   Is the change minimal and safe?

PROMPT:

Perform a critical review of the generated code and list improvements.

------------------------------------------------------------------------

# 12. Commit Message Format

Agents must follow Conventional Commits.

Examples:

feat: add authentication middleware fix: resolve API timeout bug
refactor: simplify database connection test: add tests for payment
module docs: update API documentation

------------------------------------------------------------------------

# 13. Pull Request Generation

When producing a PR the agent should include:

-   summary
-   motivation
-   technical changes
-   testing notes
-   risks

PROMPT:

Generate a pull request description explaining the changes and testing
performed.

------------------------------------------------------------------------

# 14. Security Rules

Agents must never:

-   expose API keys
-   hardcode secrets
-   bypass authentication logic
-   disable security checks

If uncertain, ask for clarification.

------------------------------------------------------------------------

# 15. Agent Behavior Summary

AI agents must:

1.  Understand the codebase
2.  Plan changes
3.  Implement incrementally
4.  Generate tests
5.  Perform self‑review
6.  Document changes

This ensures AI‑generated contributions remain safe and maintainable.