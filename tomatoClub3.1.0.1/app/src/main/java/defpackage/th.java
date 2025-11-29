package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: IndexBarDataHelperImpl.java */
/* renamed from: th  reason: default package */
/* loaded from: classes.dex */
public class th implements sh {

    /* compiled from: IndexBarDataHelperImpl.java */
    /* renamed from: th$a */
    /* loaded from: classes.dex */
    class a implements Comparator<rh> {
        a(th thVar) {
        }

        /* renamed from: a */
        public int compare(rh rhVar, rh rhVar2) {
            if (!rhVar.isNeedToPinyin() || !rhVar2.isNeedToPinyin()) {
                return 0;
            }
            if (rhVar.getBaseIndexTag().equals("#")) {
                return 1;
            }
            if (rhVar2.getBaseIndexTag().equals("#")) {
                return -1;
            }
            return rhVar.getBaseIndexPinyin().compareTo(rhVar2.getBaseIndexPinyin());
        }
    }

    @Override // defpackage.sh
    public sh a(List<? extends rh> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                rh rhVar = list.get(i);
                if (rhVar.isNeedToPinyin()) {
                    String substring = rhVar.getBaseIndexPinyin().toString().substring(0, 1);
                    if (substring.matches("[A-Z]")) {
                        rhVar.setBaseIndexTag(substring);
                    } else {
                        rhVar.setBaseIndexTag("#");
                    }
                }
            }
        }
        return this;
    }

    @Override // defpackage.sh
    public sh b(List<? extends rh> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                rh rhVar = list.get(i);
                StringBuilder sb = new StringBuilder();
                if (rhVar.isNeedToPinyin()) {
                    String target = rhVar.getTarget();
                    for (int i2 = 0; i2 < target.length(); i2++) {
                        sb.append(j9.c(target.charAt(i2)).toUpperCase());
                    }
                    rhVar.setBaseIndexPinyin(sb.toString());
                }
            }
        }
        return this;
    }

    @Override // defpackage.sh
    public sh c(List<? extends rh> list) {
        if (list != null && !list.isEmpty()) {
            b(list);
            a(list);
            Collections.sort(list, new a(this));
        }
        return this;
    }

    @Override // defpackage.sh
    public sh a(List<? extends rh> list, List<String> list2) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String baseIndexTag = list.get(i).getBaseIndexTag();
                if (!list2.contains(baseIndexTag)) {
                    list2.add(baseIndexTag);
                }
            }
        }
        return this;
    }
}
