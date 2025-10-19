# AI Provider Setup

Works with any OpenAI-compatible API.

## Quick Start (Groq - Free & Fast)

```bash
export AI_API_KEY="gsk_your_key_here"
./gradlew :server:run
```

Get key: https://console.groq.com/keys

## Other Providers

### OpenAI
```bash
export AI_API_KEY="sk-your-key"
export AI_BASE_URL="https://api.openai.com/v1"
export AI_MODEL="gpt-4o"
```

### Ollama (Local)
```bash
export AI_API_KEY="ollama"
export AI_BASE_URL="http://localhost:11434/v1"
export AI_MODEL="llama2"
```

### Anthropic (Claude)
```bash
export AI_API_KEY="sk-ant-your-key"
export AI_BASE_URL="https://api.anthropic.com/v1"
export AI_MODEL="claude-3-5-sonnet-20241022"
```

## Environment Variables

- `AI_API_KEY` - Your API key (required)
- `AI_BASE_URL` - API endpoint (optional, defaults to Groq)
- `AI_MODEL` - Model name (optional, defaults to llama-3.3-70b-versatile)
