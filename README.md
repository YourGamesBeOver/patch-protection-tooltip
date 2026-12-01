# Patch Protection Tooltip

A [RuneLite](https://runelite.net) plugin that shows a small tooltip when you hover a farming seed, seedling or
sapling, telling you what a farmer wants as payment to protect that crop. Hover the payment items themselves
(sacks, baskets, compost, coconuts, ...) and it tells you which crops they protect.

No right-click menu entries and no chat messages: just hover.

| Hovering | Tooltip |
|---|---|
| Potato seed | Protection: 2 buckets of compost |
| Maple sapling / seedling | Protection: 1 full basket of oranges |
| Grape seed | Protection: free |
| Kronos seed, hespori seed, crystal tree sapling, poison ivy seed | Immune to disease |
| Herb seeds, flower seeds, mushroom spore, belladonna seed | Can't be protected |
| Cabbages(10) | Protects: Tomato (2 sacks), Krandorian hops (3 sacks), Redberry bush (4 sacks) |
| Coconut | Protects: Dragonfruit tree (15), Magic tree (25) |
| Monkey nuts | Protects: Spirit tree (5, plus 1 monkey bar and 1 ground tooth) |
| Cabbages(4) (partly filled sack) | The line above, plus "Not full: farmers need a full sack (10)" |
| A loose cabbage | The line above, plus "Loose: farmers need a full sack (10)" |

Seeds, planted (and watered) seedlings in plant pots, saplings and coral fragments are covered. Noted items and bank
placeholders are recognised too.

Payment items are the things farmers ask for. Farmers only take sacks and baskets when they are full (10 for sacks, 5
for baskets), so partly filled ones and the loose potatoes, onions, cabbages, cooking apples, oranges, strawberries,
bananas and tomatoes that go in them still show what a full one would protect, with a reminder. Where the farmer
wants several different items (spirit trees), each of them mentions the other two. Crops are listed cheapest first.
Only regular compost is a compost payment; supercompost and ultracompost are not listed on the wiki as accepted.

## Colours: what you are carrying

The payment text is coloured by how much of it is in your inventory, so you can see at a glance whether you have what
you need. The wording does not change, only the colour of the payment:

| Colour | Meaning | Example (a magic sapling) |
|---|---|---|
| Green | You carry enough | 25 coconuts, with 25 or more in your inventory |
| Yellow | You carry some, but not enough | 25 coconuts, with 24 in your inventory |
| Red | You carry none | 25 coconuts, with none in your inventory |

- Only the **inventory** is counted (not the bank), and every stack is added up: 24 noted coconuts and 1 coconut
  count as 25.
- On a seed, seedling or sapling the payment is coloured. On a payment item every crop is coloured on its own by the
  amount of *that item* you carry: with 24 coconuts, "Dragonfruit tree (15)" is green and "Magic tree (25)" is yellow.
- Only full sacks and baskets count towards a payment. Partly filled ones and loose produce count as nothing, so what
  counts for them is the number of full sacks or baskets you carry.
- Where a farmer wants several items (spirit trees), each one is coloured on its own. On a payment item the crop name
  is green if you have everything, red if you have none of it, and yellow otherwise.
- Turn it off with "Colour by what you're carrying" to get the plain orange and grey text.

## Where it works

Each of these can be switched on or off independently (all on by default):

- Inventory
- Bank (including the inventory shown beside the bank)
- Seed vault (and its deposit interface)
- Seed box
- Group storage

## Configuration

| Option | Default | Description |
|---|---|---|
| Inventory | on | Show the tooltip on inventory items |
| Bank | on | Show the tooltip in the bank and on the inventory beside it |
| Bank placeholders | on | Show the tooltip on bank placeholders (needs Bank) |
| Seed vault | on | Show the tooltip in the seed vault and its deposit interface |
| Seed box | on | Show the tooltip on seeds in the seed box |
| Group storage | on | Show the tooltip in group storage |
| Crops without a payment | on | Also show "Can't be protected", "Immune to disease" and "free" |
| What payment items protect | on | Show which crops payment items (full sacks, coconuts, ...) protect |
| Colour by what you're carrying | on | Colour payments green, yellow or red by how many of them are in your inventory |
| Require hotkey | off | Only show the tooltip while the hotkey is held |
| Hotkey | not set | The key to hold (with no key set, the tooltip is never shown while "Require hotkey" is on) |

## Data

Payments come from the [Seeds](https://oldschool.runescape.wiki/w/Seeds) page of the Old School RuneScape Wiki and
are keyed by the `net.runelite.api.gameval.ItemID` constants. Every crop is defined once in `Crops` (its name, its
seed, seedling and sapling ids, and its payment) and the payment items in `PaymentItems`; the seed tooltips and the
payment item tooltips are both derived from that, so they cannot disagree. If Jagex changes a payment, those two
files are the only place that needs updating.

## Credits

Inspired by two existing RuneLite plugins (both BSD 2-Clause licensed):

- [patch-payment](https://github.com/PolishToaster/patch-payment) by PolishToaster, which checks patch payments
  through a menu entry and chat message.
- [herblore-recipes](https://github.com/climbridecode/herblore-recipes) by climbridecode, whose hover tooltip
  approach this plugin follows.

This plugin is an independent implementation; no code was copied from either.

## Development

Requires JDK 11 or newer (the build targets Java 11).

```
./gradlew build   # compile and run the unit tests
./gradlew run     # start a RuneLite development client with the plugin loaded
```

To log in to the development client, follow
[Using Jagex Accounts](https://github.com/runelite/runelite/wiki/Using-Jagex-Accounts).

## TODO before publishing to the Plugin Hub

- Replace the `TODO` author in `runelite-plugin.properties` and `LICENSE`.
- Add an optimised `icon.png` (at most 48x72 px).
- Add a `support=` URL to `runelite-plugin.properties` once the code is hosted.

## License

[BSD 2-Clause](LICENSE)
