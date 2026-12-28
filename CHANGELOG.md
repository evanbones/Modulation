# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [5.0.3] - 2026-12-28

### Changed

- Lowered required Neo version.

## [5.0.2] - 2026-12-28

### Fixed

- Fixed Improved Fog leaving a ring of fog at the render distance when Voxy is installed on 1.21.1.

## [5.0.1] - 2026-12-26

### Fixed

- Fixed Improved Fog not applying to terrain when Sodium and Veil are both installed.

## [5.0.0] - 2026-12-25

### Added

- Added support for Minecraft 26.4.1.
- Added Launching Pistons, which makes pistons launch players and other entities like slime blocks do (off by default).
  Ported from Fabrication.
- Added Procedural Lava, which brings back the procedurally animated lava texture from before 1.5 (off by default).
  Ported from Fabrication.

## [4.5.6] - 2026-12-22

### Fixed

- Fixed fog turning pink with Stop Unloading My Resourcepacks and Chunks Fade In.

## [4.5.5] - 2026-12-21

### Changed

- Performance improvements to Improved Fog.
- Tweaked fog fading distance to match 26.4.

## [4.5.4] - 2026-12-20

### Fixed

- Fixed errors with Sodium on 26.x.

## [4.5.3] - 2026-12-17

### Fixed

- Nicer Map Colors no longer makes sand almost white.

## [4.5.2] - 2026-12-15

### Changed

- Shift-clicking hotbar items in the creative survival inventory no longer deletes them.

## [4.5.1] - 2026-12-02

### Fixed

- Fixed Fabric crash.

## [4.5.0] - 2026-12-01

### Added

- Non-Suffocating Leaves option: leaves from every mod never suffocate you or block your view.
- No Leaf Spawns option: players and the world spawn are never placed on top of leaves.
- Localized Boss Sounds option: wither spawn, dragon death, and end portal sounds are only heard nearby.
- Private Advancement Messages option: advancement chat messages only go to the player who earned them.
- Hide Own Effect Particles option: hides your own potion particles in first person.

### Changed

- Shift-clicking with Disable Creative Inventory only deletes hotbar items again.
- Cannot Open Chest When Targeted only counts monsters that can see you and can actually reach you.

## [4.4.0] - 2026-11-23

### Added

- Added Targeting Check Range and Reveal Duration options to configure how far Cannot Open Chest When Targeted looks
  for monsters and how long Reveal Targeting Monsters makes them glow.

### Fixed

- Fixed shift-clicking items with Disable Creative Inventory only deleting them from the hotbar.
    - It now deletes them from any inventory slot, like vanilla Creative.
- Fixed Improved Fog with Iris shaders.

## [4.3.0] - 2026-11-21

### Added

- Added a Reveal Targeting Monsters option under Cannot Open Chest When Targeted:
    - When a loot container refuses to open, the monsters targeting you glow for a few seconds so you can find them.

### Changed

- Rewrote the Better Copper Tooltips and item icon overlays.
    - They also now follow NeoForge's waxing and oxidation data maps, so modded copper blocks registered there are
      recognised.

### Fixed

- Fixed Improved Fog stuttering with Vista's TVs.

## [4.2.0] - 2026-11-19

### Fixed

- Fixed shift-clicking hotbar items in the Creative survival inventory moving them instead of deleting them.
- Walls and fences no longer connect to every wall sign next to them, only to signs hung on their side, and that
  connection has its own Connect to Wall Signs option.
- Iron bars and panes no longer connect to wall signs.

## [4.1.0] - 2026-11-16

### Added

- Added a `modulation:respawn_anchor_fuel` item tag for items that can charge respawn anchors, by hand or from a
  dispenser (contains glowstone by default).

### Changed

- Chests being unopenable when targetted by mobs only applies to loot chests.

### Fixed

- Fixed water bottles on concrete powder giving an extra glass bottle when potions are stackable.

## [4.0.9] - 2026-11-16

### Fixed

- Mobs no longer spin in place when standing inside passable leaves.

## [4.0.8] - 2026-11-15

### Fixed

- Fixed crash with Better Bees.

## [4.0.7] - 2026-11-12

### Fixed

- Fixed crash with latest JEI.

## [4.0.6] - 2026-10-20

### Changed

- Loosened JEI version requirement.

## [4.0.5] - 2026-10-19

### Fixed

- Fixed non-weathering blocks with a `weathered_`, `exposed_` or `oxidized_` id prefix being named and grouped as
  another mod's block.

## [4.0.4] - 2026-10-19

### Fixed

- Fixed crash with JEI 19.64+.

## [4.0.3] - 2026-10-18

### Fixed

- Fixed crash with latest Vanilla Backport.

## [4.0.2] - 2026-10-17

### Fixed

- Fixed Passable Foliage crash with certain mods.

## [4.0.1] - 2026-10-16

### Fixed

- Fixed control+drag in the crafting grid not working on 26.3.
- Fixed crash with Chunks Fade In.

## [4.0.0] - 2026-10-16

- Ported to 26.1, 26.2, and 26.3.

### Changed

- Some features are only available on 1.21.1. On 26.x:
    - The Bugfixes module only has Improved Fog. Use [Debugify](https://modrinth.com/mod/debugify) for general bugfixes.
    - Slot Highlight Behind Item, Extended Clouds, Cursor Feedback, and Ender Pearl Sound are removed, as vanilla
      already does these.
    - Leaf particles for the passable foliage module no longer need Vanilla Backport, as they use vanilla's own leaf
      particles.
    - Figura integration is not available (still 1.21.1-only).
- YACL is now an optional dependency.

## [3.6.3] - 2026-10-07

### Fixed

- Fixed improved fog breaking Chunks Fade In.
- Fixed improved fog breaking mods that replace the clouds, such as Cloud Layers.

## [3.6.2] - 2026-10-02

### Fixed

- Fixed panorama screenshots.

## [3.6.1] - 2026-10-01

### Added

- Added JEI support for Slot Highlight Behind Item.

### Fixed

- Fixed Better Clouds rendering with improved fog.
- Fixed Slot Highlight Behind Item hiding the slot highlight on focused Trinkets slots.

## [3.6.0] - 2026-09-30

### Changed

- Backported render distance fog from 26.4 (replacing the old approach to horizon fading).

## [3.5.2] - 2026-09-22

### Added

- Added Smooth Light Transitions tweak (disabled by default), which fades light changes in and out over time.

## [3.5.1] - 2026-09-20

### Fixed

- Fixed slot highlight depth issues.

## [3.5.0] - 2026-09-20

### Added

- Added a Brainier Bees module, ported from Brainier Bees by dopadream.
    - Replaces the vanilla goal-based bee AI with a brain-based one, with dedicated tasks for wandering, finding
      flowers, pollinating, growing crops, locating a hive, and flying home.
    - Bees no longer pile up against ceilings, and they pathfind around ladders instead of hovering into them.
    - Hives that are gone, full, unreachable or have a campfire under them are temporarily blacklisted, so a bee looks
      elsewhere instead of retrying the same one forever.
    - Flowers under water are skipped, and a flower the bee can't path to is abandoned instead of blocking
      pollination.
    - Configurable wander radius, flower search range, and ladder avoidance.
    - The module is disabled automatically if Brainier Bees is installed.
- Added a Panorama Screenshot tweak, ported from Panorama Screenshot by Fridtjof-DE.
    - Adds a keybind (F4 by default) that captures the six `panorama_0.png` - `panorama_5.png` images used for title
      screen panoramas, saved into the screenshots folder at a configurable resolution.
    - The tweak and its keybind are disabled automatically if Panorama Screenshot is installed.
- Added a Fix Ghast Direction bugfix, ported from Ghast Direction by Roundaround.
    - Idle ghasts keep whichever way they drifted in instead of snapping back to face due south whenever they stop
      moving.
    - Disabled automatically if Ghast Direction is installed.
- Added a config option to disable Sunbathing Godrays patches.

### Changed

- Sunbathing Godrays patches are now resource-pack driven.
- Backend cleanups.

## [3.4.6] - 2026-09-18

### Added

- Added a Leaves Support Blocks gameplay tweak.
    - Leaves act as a solid surface for placement, so torches, rails, ladders, signs, and other blocks can be placed on
      and attached to them. Applies to any leaves in the `#minecraft:leaves` tag, including modded ones.
- Added a Monsters Leave Boats gameplay tweak.
    - Hostile mobs dismount boats when attacked, so they can no longer be trapped in a boat and cheesed.

## [3.4.5] - 2026-09-17

### Fixed

- Fixed issue with End island generation.

## [3.4.4] - 2026-09-12

### Fixed

- Fixed depth test for certain items in EMI.

## [3.4.3] - 2026-09-11

### Fixed

- Various slot highlight fixes, mostly related to EMI/REMI.

## [3.4.2] - 2026-09-07

### Added

- Added a Dirt Paths Under Blocks bugfix tweak (MC-84731), ported from Path under Fence Gates by Steveplays28.
    - Dirt paths now survive under blocks like fence gates, trapdoors, top slabs, glass panes, wall signs, and bells,
      and a shovel can flatten dirt under those blocks.
    - Wall torches can be attached to dirt path blocks.
    - Automatically disabled if Path under Fence Gates is installed.
- Added a Fix Shield Sounds bugfix tweak (MC-255756).

### Fixed

- Fixed Slot Highlight Behind Item removing the slot highlight entirely from Trinkets slots.

## [3.4.1] - 2026-09-06

### Changed

- Adjusted Debugify conditional loading (turns out the 1.21 version is pretty far behind the 26.x versions).

### Fixed

- Fixed issues with Reliable EMI (ironic).

## [3.4.0] - 2026-09-06

### Added

- Added 52 vanilla bugfix tweaks ported from newer versions of Debugify.
    - They cover various entity, sound, statistic, worldgen, and server bugs, and each one has its own toggle.
    - All automatically disable themselves if Debugify is present.
    - Bugs that NeoForge already patches itself are automatically disabled on Neo.

### Changed

- Split the Bugfixes config section into subsections.
- Switched to MixinConstraints for conditional mixins.
- Slot highlight rendering behind items now also applies to EMI's recipe and sidebar slots.
- Improved the MC-259387 fix.

### Fixed

- Fixed Chat Markdown formatting with Chat Patches installed.

## [3.3.2] - 2026-09-05

### Added

- Added Dyed Flames integration for fire tweaks.

### Fixed

- Possibly fixed issues with Sunbathing Godrays???? Again????

## [3.3.1] - 2026-09-04

### Added

- Added Slot Highlight Behind Item tweak to draw most of the slot hover highlight underneath the item instead of on top
  of it.
    - Backported from 1.21.2, using the same `slot_highlight_back` and `slot_highlight_front`
      sprites under the vanilla paths, so existing resource packs should work as expected.

## [3.3.0] - 2026-09-04

### Added

- Added Extended Clouds module: renders the cloud layer far past its vanilla radius, with a configurable distance
  multiplier. Ported from the Extended Clouds mod.

## [3.2.2] - 2026-09-03

### Fixed

- Actually fixed the Sunbathing Godrays rays shining through caves this time.
- The sky underground now fades out instead of snapping.

## [3.2.1] - 2026-09-03

### Fixed

- Fixed the Sunbathing Godrays rays shining through caves with Horizon Fix enabled.
- Improvements to the cave sky fix.

## [3.2.0] - 2026-08-29

### Added

- Added Less Annoying Fire tweak to lower fire screen overlay and hide it with Fire Resistance or fire immunity.
- Added Pixel Consistent Block Drops tweak to render dropped 3D block items with Survival Test-style pixel scale.
- Added Dispenser Shears Pumpkins tweak to allow dispensers with shears to carve pumpkins.
- Added Water Bottles On Concrete Powder tweak to solidify concrete powder into concrete using water bottles or
  dispensers.
- Added Allow Mobs to Cross Rails tweak to fix MC-33359 where mobs refuse to pathfind across railway tracks.

## [3.1.0] - 2026-08-27

### Added

- Added a tweak to disable farmland creation.
- Added a tweak to disable path creation.
- Added a tweak to disable Ender Pearl damage when thrown.
- Added a tweak to place Farmer's Delight stoves unlit.

### Fixed

- Axe stripping is now properly disabled for all modded woodtypes when enabled.

## [3.0.0] - 2026-08-19

### Added

- Added a ton of tweaks adapted from Forgery, and some more unique ones!
    - Added Better Pause Freezing tweak to freeze animated textures when paused in singleplayer.
    - Added Colored Crack Particles tweak to make item breaking particles inherit dye tints.
    - Added Ghast Charging Animation tweak restoring the classic charging animation.
    - Added Legible Signs tweak to adjust sign text contrast against wood.
    - Added Campfires Set Entities On Fire tweak.
    - Added Disable Axe Stripping tweak.
    - Added Disable Copper Scraping tweak.
    - Added No Dinnerlava tweak to disable single-block lava pockets in the Nether.
    - Added Ender Pearl Sound tweak to play teleport sounds on impact.
    - Added Spawn Egg Cracking particles and sound tweak.
    - Added Disable Anvil Damage tweak to prevent anvils from taking damage or breaking.
    - Added Loyalty tridents returning from the void).
    - Added Cactus Punching Hurts tweak.
    - Added Chaining Creepers tweak.
    - Added Furnace Minecart Accepts Any Fuel tweak.
    - Added InfiBows / Infinity bows require no arrows tweak.
    - Added Tridents Accept Sharpness enchantment tweak.
    - Added Bedrock-like Impaling damage on wet entities tweak.
    - Added Nether Cauldron water evaporation tweak.
    - Added Fire Aspect behaves as flint & steel tweak.
    - Added Cannot Open Chest When Targeted tweak.
    - Added Chat Markdown formatting support in chat messages.
    - Added Cursor Feedback tweak to change the mouse cursor shape over buttons, sliders, text fields, scroll bars,
      disabled widgets, and clickable text links.
        - Also supports EMI widgets/text fields.

## [2.2.5] - 2026-08-17

### Added

- Added an option to make passable foliage act like scaffolding.

### Removed

- Removed the density memoization fix (moved to Lithostitched).
- Removed the anvil module (moved to Experience Obliterator).

## [2.2.4] - 2026-08-10

### Fixed

- Fixed the horizon band reappearing with Sunbathing Godrays installed.

## [2.2.3] - 2026-08-09

### Added

- Added an option to fix horizon banding and skies rendering in caves (most noticeable with mods that modify fog, like
  No Man's Land).

## [2.2.2] - 2026-08-04

### Removed

- Removed block grid module.

## [2.2.1] - 2026-08-04

### Added

- Added a config option to toggle the custom Creative delete button.

### Fixed

- Fixed Creative delete button incompatibility with Not Enough Recipe Book (NERB).

## [2.2.0] - 2026-08-04

### Added

- Added a Block Grid & Surface Offsets module.
- Added a Clear Inventory / Destroy Item button to the survival inventory screen when Creative inventory is disabled.

### Changed

- The Passable Foliage module now uses a tag for passable leaves (`modulation:passable_leaves`).

### Fixed

- Fixed third-person camera acting strange when passing through foliage.

## [2.1.0] - 2026-07-29

### Added

- Added a setting (with optional Vanilla Backport integration) for passable foliage.

### Removed

- Removed Inventorio compat (wasn't working anyway).

## [2.0.0] - 2026-07-28

### Added

- Added a tweak to disable the Creative inventory screen, with compatibility
  for [Inventorio](https://modrinth.com/mod/inventorio)'s inventory screen, ported from Raspberry Core 1.20 (MIT).
- Added a Vanilla Walls module (ported from BetterWalls, AGPL-3.0-only) with toggleable connection tweaks: walls connect
  to fences, fences connect to walls/bars, and bars/panes connect to fences.

### Changed

- Split the Vanilla module into five submodules (Bugfixes, Anvil, Visual, Gameplay, GUI) so each config category is
  easier to navigate.
    - Note: this resets any previously customized Vanilla tweaks back to their defaults, since they're now stored under
      new config keys.
- Backend rewrites.

## [1.9.0] - 2026-07-15

### Added

- Added a vanilla tweak to configure chat duration.

## [1.8.0] - 2026-07-13

### Added

- Added a vanilla tweak to control+drag to move items to the inventory crafting grid.

## [1.7.2] - 2026-07-12

### Fixed

- Fixed concurrency issue with Fancy Tab Sections.

## [1.7.1] - 2026-07-08

### Added

- Added blacklist tags for tooltip features.

## [1.7.0] - 2026-07-03

### Added

- Added an option for Campfires to place unlit.
- Added an option for flammable cobwebs.

### Changed

- Switched from Cloth Config to YACL.
- Backend rewrites.

## [1.6.2] - 2026-07-02

### Fixed

- Improved tooltip matching with mods that use dynamic resources.

## [1.6.1] - 2026-07-02

### Added

- Improved mod compatibility for tooltips.
- Added tags for waxed, trapped, and infested items.

## [1.6.0] - 2026-07-02

### Added

- Added config options for waxed, trapped, and infested tooltips.

## [1.5.0] - 2026-05-14

### Added

- Added config option for nicer map colors.

## [1.4.1] - 2026-04-16

### Fixed

- Fixed crash with Inhabitants.

## [1.4.0] - 2026-04-16

### Fixed

- Fixed chain staff recipe on 1.20.
- Added chain and zipline staffs to the creative menu when enabled.

## [1.3.1] - 2026-04-13

### Fixed

- Fixed mixin crash again.

## [1.3.0] - 2026-04-13

### Added

- Added recipes for the Chain Staff.
- Added config option to require Chains in the player's inventory when using the chain staff (default: true).

### Changed

- The Reconnectible Chains module is now disabled by default (does not affect existing configs).

### Fixed

- Fixed Reconnectible Chains post summoning animation not playing properly on 1.21.1.

## [1.2.1] - 2026-04-13

### Fixed

- Fixed mixin crash.

## [1.2.0] - 2026-04-13

### Added

- Added a fix for a vanilla performance issue that should speed up Tectonic world generation by ~30%.

## [1.1.4] - 2026-04-12

### Fixed

- Fixed server kicking players on 1.20.1.

## [1.1.3] - 2026-04-06

### Fixed

- Fixed crash with Zenith.

## [1.1.2] - 2026-04-02

### Fixed

- Fixed crash with Apotheosis.

## [1.1.1] - 2026-03-31

### Added

- Added a tweak to fix a vanilla bug where datapack filters in pack.mcmeta would disable all paths in that namespace.

## [1.1.0] - 2026-03-28

### Added

- Added a tweak to fix a vanilla bug where experience levels disappear when changing dimensions without portals (e.g.
  when teleporting between worlds).
- Added four new anvil-related tweaks:
    - Remove Anvil Limit: Removes the 'Too Expensive!' limit for anvils
    - No Anvil Enchant Cost: Removes the experience cost for combining enchantments.
    - No Anvil Repair Cost: Removes the experience cost for anvil repairs (using materials or combining damaged items).
    - No Anvil Rename Cost: Removes the experience cost for all anvil renames.

### Removed

- Removed the combat music module as it's now used in my other mod Mini Music Tweaks.

## [1.0.2] - 2026-03-26

### Fixed

- Fixed certain tags not working without Reconnectible Chains.

## [1.0.1] - 2026-03-13

### Fixed

- Fixed crash on dedicated servers.

## [1.0.0] - 2026-03-10

- Initial release.