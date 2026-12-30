# Forge Adventure HD Retexture

Repainted 4x art for the Adventure mode of [Forge](https://github.com/Card-Forge/forge). Characters, enemies, portraits, items, towns, dungeons, roads, trees, shop signs, the painted screen backgrounds, buttons, panels and small icons have new art. Text keeps the game's original font unless you add the [optional font zip](#optional-smooth-font). Everything keeps its original size on screen, and no original game file is replaced.

![The original art on the left, the new art on the right](pictures/before-and-after.png)

## Install

1. Close Forge.
2. Download `forge-hd-retexture.zip` from the [Releases page](https://github.com/tokipokiokidoki/forge-adventure-hd-retexture/releases/latest). The green "Code" button does not include the art.
3. Extract it into your Forge folder, the one with `forge-adventure.exe` in it. `hd-sprites.jar` and the `retexture` and `retextureUI` folders should end up right next to `forge-adventure.exe`.
4. Follow the steps for the way you start the game.

### If you use Forge Launcher

Your Forge folder is shown in the launcher under **Settings > Install folder**.

1. On the **Play** tab, find **Forge Adventure** and click the cog button next to it (**Java options**).
2. Under **Extra Java arguments**, paste this line. Keep anything that is already there and put a space between them.

   ```
   -javaagent:hd-sprites.jar
   ```

3. Click **Save**, then **Play**.

You only need to do this once. Your memory setting stays as it is.

### If you start the exe

Start `forge-adventure.exe` as usual. There is nothing to set up.

If you still see the old art, start `forge-adventure-hd.cmd` instead.

## Optional: smooth font

`forge-hd-font.zip` on the [Releases page](https://github.com/tokipokiokidoki/forge-adventure-hd-retexture/releases/latest) replaces the blocky pixel letters in Adventure mode with the Literata font. Text takes up the same space as before.

1. Install the main zip first. Your Forge folder should have a `retextureUI` folder.
2. Close Forge and extract `forge-hd-font.zip` into the same Forge folder.

To get the original font back, delete `retextureUI/adventure/common/skin/LanaPixel.png`. Turning off the whole `retextureUI` folder also turns the font off. Chinese, Japanese and Korean text keeps the original letters. The font uses about 170 MB more graphics memory.

![The original font and the smooth font](pictures/font.png)

## Already have an earlier download?

Close Forge, download the zip again and extract it over the old one. Replace the files when asked. This adds the new buttons, panels and small icons, the signed menu pictures and the moving robe.

## After a Forge update

Updating with Forge Launcher deletes files that are not part of Forge, so it may remove this pack. If the old art is back, or the game no longer starts from the launcher, extract the zip into your Forge folder again.

## Turn it off or remove it

- **Off:** rename the `retexture` and `retextureUI` folders and restart the game. Rename them back to turn the new art on again.
- **Only the buttons off:** rename just `retextureUI`. It holds the buttons, panels, key pictures and small icons, plus the font if you added it.
- **Only the moving robe off:** delete `title_bg.move.png` and `title_bg.move.txt` in `retexture/adventure/common/ui`. The menu picture stands still again.
- All of these work with the launcher and the exe.
- **Remove:** if you use Forge Launcher, first delete `-javaagent:hd-sprites.jar` from **Extra Java arguments** and click **Save**. Then delete `forge-adventure.l4j.ini`, `forge-adventure-hd.cmd`, `forge-adventure-hd.sh`, `hd-sprites.jar`, `HD-SPRITES-README.txt`, `HD-FONT-README.txt` if you have it, and the `retexture` and `retextureUI` folders. Don't delete only `hd-sprites.jar`, because the game won't start without it until the rest is gone too.

## Use your own art

The `retexture` and `retextureUI` folders are laid out like the game's `res` folder. The game looks in `retexture` first, then in `retextureUI`, and uses its own image when neither has one. An image must be a PNG exactly 4 times the original width and height, or 2 times for screens in the `ui` folders of `retexture`.

## Good to know

- Tested on Windows with Forge 2.0.17-SNAPSHOT-12.28. Other versions may work but are not tested.
- Mac and Linux: `forge-adventure-hd.sh` is included but not tested. Android is not supported.
- The add-on also fixes a bug in Forge that could freeze the game while it creates a new world.
- In testing, the new art used about 1.2 GB more graphics memory, and maps took 1 to 2 seconds to open.

## Pictures

The robe of the figure on the menu moves in the wind:

![The menu with the moving robe](pictures/moving-menu.gif)

![Title screen, inn and shard trader, before and after](pictures/screens-before-and-after.png)

![Buttons, keys, mana symbols, map frame and arena, before and after](pictures/buttons-and-panels.png)

![Characters, old next to new](pictures/characters.png)

![Shop signs, old next to new](pictures/shop-signs.png)

## Credits and license

The optional font is [Literata](https://github.com/googlefonts/literata), copyright 2017 The Literata Project Authors, under the [SIL Open Font License 1.1](https://openfontlicense.org).

The art is based on Forge's own images. The code in `source` builds `hd-sprites.jar`. Forge is licensed under the GPL-3.0, and this project uses the same license (see `LICENSE`).

This is an unofficial fan project. It is not affiliated with or endorsed by the Forge team or Wizards of the Coast. Magic: The Gathering belongs to Wizards of the Coast.
