package com.gen.p172mh.webapp_extensions.views.player.custom;

import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.j */
/* loaded from: classes4.dex */
public class C5664j {
    /* renamed from: a */
    public static String m51701a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "1080P" : "720P" : "480P" : "360P";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static int m51700a(String str) {
        char c;
        switch (str.hashCode()) {
            case 1572803:
                if (str.equals("360P")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1604516:
                if (str.equals("480P")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1688123:
                if (str.equals("720P")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 46737881:
                if (str.equals("1080P")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c == 1) {
                return 2;
            }
            if (c == 2) {
                return 3;
            }
            if (c == 3) {
                return 4;
            }
        }
        return 1;
    }

    /* renamed from: a */
    public static C5665k m51699a(List<C5665k> list, int i) {
        if (list == null || list.size() == 0) {
            return null;
        }
        C5665k kVar = list.get(0);
        for (C5665k kVar2 : list) {
            if (kVar2.m51694e() == i) {
                kVar = kVar2;
            }
        }
        return kVar;
    }
}
