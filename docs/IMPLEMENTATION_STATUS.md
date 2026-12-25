# TokenLens implementation status

## Completed in v0.1.0
- Android project skeleton
- Compose theme foundations
- Four-tab navigation
- Dashboard / Analytics / Counter / Settings first-pass screens
- Design palette adapted from the supplied Stitch design system
- Demo data labeled as demo

## Next milestones
1. Complete all six visual screens, including dedicated OpenAI Connection and Budget screens.
2. Add real theme selection (Light / Dark / System) and persistence.
3. Add secure local API key storage.
4. Implement OpenAI API request path and parse usage fields returned by responses.
5. Implement organization usage/cost reporting with Admin API credentials, with clear permission and security warnings.
6. Add local history, analytics, budget alerts, export, and tests.

## Important product truth
TokenLens cannot read usage from the regular ChatGPT Android app or infer a user's remaining ChatGPT Free messages. OpenAI API usage and ChatGPT subscription limits are separate products. The app must label estimates, locally observed API usage, and provider-reported organization usage separately.
