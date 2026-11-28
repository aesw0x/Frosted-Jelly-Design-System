<div align="center">
  <img src="assets/frosted-jelly-banner.svg" alt="Frosted Jelly — a calm, tactile design system for media-rich interfaces" width="100%" />

  <br />

  <p><strong>A calm foundation. A little atmosphere. A tactile finish.</strong></p>

  <p>
    Frosted Jelly is a portable visual language for expressive, content-led products.<br />
    It pairs quiet monochrome surfaces with artwork color, frosted layers, rounded forms, and considered motion.
  </p>

  <p>
    <a href="https://github.com/aesw0x/arcmusic"><strong>Explore Arc Music ↗</strong></a>
    &nbsp;·&nbsp;
    <a href="#documentation">Documentation</a>
    &nbsp;·&nbsp;
    <a href="#principles">Principles</a>
  </p>
</div>

<br />

## Overview

Frosted Jelly gives teams a coherent way to build interfaces that feel soft, focused, and alive. The system starts with a restrained neutral foundation, then lets meaningful media bring in color. Glass, shape, and motion add depth while keeping content clear.

**Arc Music** is an example app built with Frosted Jelly. Explore the app to see the system applied across playback, artwork-led pages, navigation, search, stats, and more.

Frosted Jelly also includes a reusable Android/Compose library and a bundled demo app. The library owns the tokens, theme, cards, glass treatment, and motion primitives; the app demonstrates them without burying reusable code in screen-specific implementations.

> The `frosted-jelly` module is the reusable Compose library. The `app` module is the Frosted Jelly demo with application ID `com.aeswox.frostedjelly`.

## At a glance

| Foundation | Frosted Jelly approach |
| --- | --- |
| **Color** | Quiet monochrome surfaces; purposeful color from meaningful content |
| **Surfaces** | Flat quiet cards on plain backgrounds; frosted glass reserved for layers over artwork or moving content |
| **Shape** | Rounded geometry with a clear hierarchy from capsules to large panels |
| **Motion** | Tactile feedback and fluid transitions that support the interaction |
| **Content** | Contrast, scrims, and adaptive color designed into each composition |

## Principles

### Keep the canvas quiet
Use neutral surfaces and controls to give important content room to lead.

### Let media set the mood
Draw accent color from artwork or other meaningful content, and protect the legibility of text and controls.

### Use depth with restraint
Frost, tint, blur, and subtle texture distinguish floating layers without obscuring what is underneath.

### Make touch feel considered
Use small, responsive feedback and smooth transitions. Motion should clarify cause and effect, not compete with content.

### Design for real conditions
Plan contrast, fallbacks, accessibility, and changing screen sizes as part of the composition.

## Documentation

| Guide | What you’ll find |
| --- | --- |
| [Foundations](Foundations/FOUNDATIONS.md) | Color, typography, shape, glass, artwork atmosphere, and interaction foundations |
| [Tokens](Tokens/TOKENS.md) | Reference values for palette, type, spacing, shape, effects, sizing, and motion |
| [Components](Components/COMPONENTS.md) | Reusable visual contracts and component-state guidance |
| [Patterns](Patterns/README.md) | Screen compositions, Now Playing, layouts, and scrim recipes |
| [Motion](Motion/MOTION.md) | Interaction choreography, timing, and motion guardrails |
| [Platform guidance](Platform/PLATFORM.md) | Rendering paths, blur fallbacks, and implementation boundaries |
| [Accessibility](Accessibility/ACCESSIBILITY.md) | Interaction targets, semantics, readable content, reduced motion, and verification |
| [Responsive layouts](Responsive/RESPONSIVE.md) | Guidance for adapting compositions to different app windows and form factors |
| [Arc Music example map](Reference/ARC_MUSIC_REFERENCE.md) | Screens and source locations where Frosted Jelly is used in Arc Music |

## See it in a product

### [Arc Music](https://github.com/aesw0x/arcmusic)

Arc Music is a music player built with Frosted Jelly. Browse the source and app screens to see the system in context—from frosted playback controls and artwork-led detail pages to custom motion and Now Playing.

## Using Frosted Jelly

Start with the [foundations](Foundations/FOUNDATIONS.md), then use the [tokens](Tokens/TOKENS.md), [component contracts](Components/COMPONENTS.md), and [patterns](Patterns/README.md) together. Treat the documented values as shared defaults; adapt them only when the product, platform, or accessibility needs call for it, and keep the visual relationships intact.

Frosted Jelly is implementation-agnostic as a visual language. The included `frosted-jelly` library provides an Android implementation using Jetpack Compose and Material 3; Arc Music demonstrates the same contracts in a full product.

### Choose the card by its background

Use `FrostedQuietCard` for every card placed directly on the plain light or dark page background. It uses a 32dp rounded shape, `surfaceContainer` at 55% alpha, no border, no shadow, and no blur. Reserve `FrostedGlassCard` for floating layers over artwork, lists, video, or other content that should remain visible through the surface. Keep text and controls in the foreground layer so they stay sharp.

## Run the demo

From the repository root:

```bash
./gradlew :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`. The current Home demo follows the system light/dark setting and shows the exact page backgrounds and an Inter type specimen inside the default borderless quiet card. Both color schemes cover the current Home screen, both card components, typography, spacing, and motion primitives.

## License

No license file is currently included. Add a license before redistributing or reusing this work outside your own projects.
