# Hack Android Clock to Show Smileys
![smiley screenshot](smiley_demo.png)

## Okey, but how do i read the clock?
There are 3 eyebrow symbols, 6 eye symbols and 10 mouth symbols.

As it can be seen here..

https://github.com/YeaminSarder/SmileyClock/blob/f89e58ea83b18336484a536e248da6850025f79f/app/src/main/java/yeamin/sarder/smileyclock/Smiley.java#L3-L16

Well, That makes 180 smileys in total.

but we have 1440 minutes in a day right?

Color matters too!

There are 8 colors..

https://github.com/YeaminSarder/SmileyClock/blob/bcfde48c7c624a42f959decd2b92694d9ee1a488/app/src/main/java/yeamin/sarder/smileyclock/Prefs.java#L32-L42

That makes it possible to distinguish all 8*180 minutes.

Here is how it is done

https://github.com/YeaminSarder/SmileyClock/blob/bcfde48c7c624a42f959decd2b92694d9ee1a488/app/src/main/java/yeamin/sarder/smileyclock/MyClass.java#L26-L31

For instruction on how to build and use this project see https://github.com/LSPosed/LSPosed
Requires Rooted android device with Zygisk enabled.
Tested on Lineageos 23 (fogos)

Btw, the screenshot was taken at 12:22pm
