# Forge Adventure HD Retexture

Repainted 4x art for the Adventure mode of [Forge](https://github.com/Card-Forge/forge). Characters, enemies, portraits, items, towns, dungeons, roads, trees, shop signs and the painted screen backgrounds have new art. Buttons, panels, text and small icons still use the original art. Everything keeps its original size on screen, and no original game file is replaced.

![The original art on the left, the new art on the right](pictures/before-and-after.png)

## Install

1. Close Forge.
2. Download `forge-hd-retexture.zip` from the [Releases page](https://github.com/tokipokiokidoki/forge-adventure-hd-retexture/releases/latest). The green "Code" button does not include the art.
3. Extract it into your Forge folder, the one with `forge-adventure.exe` in it. `hd-sprites.jar` and the `retexture` folder should end up right next to `forge-adventure.exe`.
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

## After a Forge update

Updating with Forge Launcher deletes files that are not part of Forge, so it may remove this pack. If the old art is back, or the game no longer starts from the launcher, extract the zip into your Forge folder again.

## Turn it off or remove it

- **Off:** rename the `retexture` folder and restart the game. Rename it back to turn the new art on again. This works for both the launcher and the exe.
- **Remove:** if you use Forge Launcher, first delete `-javaagent:hd-sprites.jar` from **Extra Java arguments** and click **Save**. Then delete `forge-adventure.l4j.ini`, `forge-adventure-hd.cmd`, `forge-adventure-hd.sh`, `hd-sprites.jar`, `HD-SPRITES-README.txt` and the `retexture` folder. Don't delete only `hd-sprites.jar`, because the game won't start without it until the rest is gone too.

## Use your own art

The `retexture` folder is laid out like the game's `res` folder. The game looks there first and uses its own image when there is none. An image must be a PNG exactly 4 times the original width and height, or 2 times for screens in `ui` folders.

## Good to know

- Tested on Windows with Forge 2.0.17-SNAPSHOT-12.28. Other versions may work but are not tested.
- Mac and Linux: `forge-adventure-hd.sh` is included but not tested. Android is not supported.
- The add-on also fixes a bug in Forge that could freeze the game while it creates a new world.
- In testing, the new art used about 1.2 GB more graphics memory, and maps took 1 to 2 seconds to open.

## Pictures

![Title screen, inn and shard trader, before and after](pictures/screens-before-and-after.png)

![Characters, old next to new](pictures/characters.png)

![Shop signs, old next to new](pictures/shop-signs.png)

## Credits and license

The art is based on Forge's own images. The code in `source` builds `hd-sprites.jar`. Forge is licensed under the GPL-3.0, and this project uses the same license (see `LICENSE`).

This is an unofficial fan project. It is not affiliated with or endorsed by the Forge team or Wizards of the Coast. Magic: The Gathering belongs to Wizards of the Coast.
