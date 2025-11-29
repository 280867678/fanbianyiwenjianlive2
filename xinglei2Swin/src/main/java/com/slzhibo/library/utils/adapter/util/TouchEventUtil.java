package com.slzhibo.library.utils.adapter.util;

public class TouchEventUtil {
    public static String getTouchAction(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknow:id=");
        stringBuilder.append(i);
        String stringBuilder2 = stringBuilder.toString();
        if (i == 0) {
            return "ACTION_DOWN";
        }
        if (i == 1) {
            return "ACTION_UP";
        }
        if (i == 2) {
            return "ACTION_MOVE";
        }
        if (i != 3) {
            return i != 4 ? stringBuilder2 : "ACTION_OUTSIDE";
        } else {
            return "ACTION_CANCEL";
        }
    }
}
