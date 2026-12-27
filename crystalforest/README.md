# Crystal Forest (Minecraft Java 1.21.1, Fabric)

Not yet compiled or tested. If the build fails, copy the red error text and send it back.

## Build without installing anything (GitHub)
1. Make a free GitHub account and a new repository.
2. Upload everything inside this folder, including the hidden `.github` folder.
   If the upload skips it, use "Add file > Create new file", name it
   `.github/workflows/build.yml` and paste in that file's contents.
3. Open the Actions tab, wait for "Build mod" to finish, download `crystalforest-jar` and unzip it.

## Play
1. Install Fabric Loader for Minecraft 1.21.1 (fabricmc.net).
2. Put these in your `mods` folder: the jar without "sources" in its name, Fabric API (1.21.1),
   TerraBlender for Fabric (1.21.1).
3. Make a NEW world. To find things:
   `/locate biome crystalforest:crystal_forest`
   `/locate structure crystalforest:ruined_tower`
   `/locate structure crystalforest:crystal_shrine`
