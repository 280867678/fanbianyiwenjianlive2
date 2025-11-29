package com.video.editor.ffmpeg;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Iterator;

public class CmdList extends ArrayList<String> {
    public CmdList append(String str) {
        add(str);
        return this;
    }

    public CmdList append(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("");
        add(stringBuilder.toString());
        return this;
    }

    public CmdList append(float f) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(f);
        stringBuilder.append("");
        add(stringBuilder.toString());
        return this;
    }

    public CmdList append(StringBuilder stringBuilder) {
        add(stringBuilder.toString());
        return this;
    }

    public CmdList append(String[] strArr) {
        for (String str : strArr) {
            CharSequence charSequence = "";
            if (!str.replace(ConstantUtils.PLACEHOLDER_STR_ONE, charSequence).equals(charSequence)) {
                add(str);
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Iterator it = iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(str);
        }
        return stringBuilder.toString();
    }
}
