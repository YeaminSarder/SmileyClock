package yeamin.sarder.smileyclock;

import static de.robv.android.xposed.XposedHelpers.findAndHookMethod;
import static de.robv.android.xposed.XposedHelpers.getObjectField;
import static yeamin.sarder.smileyclock.Prefs.*;

import android.graphics.Color;
import android.widget.TextView;

import java.util.Calendar;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public class MyClass implements IXposedHookLoadPackage{
    public void handleLoadPackage(final LoadPackageParam lpparam) throws Throwable {
        XposedBridge.log("Loaded app2: " + lpparam.packageName);
        if (!lpparam.packageName.equals("com.android.systemui")) return;
        findAndHookMethod("com.android.systemui.statusbar.policy.Clock", lpparam.classLoader, "updateClock", boolean.class ,new XC_MethodHook() {
            @Override
            protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                TextView tv = (TextView) param.thisObject;
                Calendar c = (Calendar) getObjectField(param.thisObject,"mCalendar");
                int hour = c.get(Calendar.HOUR_OF_DAY);
                int minutes = c.get(Calendar.MINUTE);
                int offset = (hour * 60 + minutes) % (1440/color.length);
                String text = String.valueOf(offset);
                tv.setText(text);
                tv.setTextColor(color[hour * color.length / 24]);
            }
        });
        XposedBridge.log("Loaded app: " + lpparam.packageName);
    }
}
