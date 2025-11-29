package com.video.editor.ffmpeg;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class CmdList extends ArrayList<String> {
    public CmdList append(String str) {
        add(str);
        return this;
    }

    public CmdList append(int i) {
        add(i + "");
        return this;
    }

    public CmdList append(float f) {
        add(f + "");
        return this;
    }

    public CmdList append(StringBuilder sb) {
        add(sb.toString());
        return this;
    }

    public CmdList append(String[] strArr) {
        for (String str : strArr) {
            if (!str.replace(ConstantUtils.PLACEHOLDER_STR_ONE, "").equals("")) {
                add(str);
            }
        }
        return this;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it2 = iterator();
        while (it2.hasNext()) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(it2.next());
        }
        return sb.toString();
    }
}
