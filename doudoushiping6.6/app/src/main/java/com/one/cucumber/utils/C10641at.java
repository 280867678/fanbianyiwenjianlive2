package com.one.cucumber.utils;

import android.graphics.Point;
import android.text.TextUtils;
import android.widget.EditText;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.Search;
import com.one.cucumber.entity.event.SearchEvent;
import com.xiaomi.mipush.sdk.C16737c;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.one.cucumber.utils.at */
/* loaded from: classes4.dex */
public final class C10641at {

    /* renamed from: a */
    public static final int f36150a = 1;

    /* renamed from: b */
    public static final int f36151b = 2;

    /* renamed from: f */
    private static boolean f36152f;

    /* renamed from: g */
    private static volatile C10641at f36153g;

    /* renamed from: h */
    private static volatile Map<String, C10641at> f36154h;

    /* renamed from: c */
    private int f36155c = 5;

    /* renamed from: e */
    private ArrayList<Point> f36157e = new ArrayList<>();

    /* renamed from: d */
    private ArrayList<LabelSearch> f36156d = new ArrayList<>();

    private C10641at() {
    }

    /* renamed from: a */
    public static C10641at m36524a() {
        if (f36153g == null) {
            synchronized (C10641at.class) {
                if (f36153g == null) {
                    f36153g = new C10641at();
                }
            }
        }
        return f36153g;
    }

    /* renamed from: a */
    public static C10641at m36518a(String str) {
        if (f36154h == null) {
            f36154h = new HashMap();
        }
        if (f36154h.containsKey(str)) {
            return f36154h.get(str);
        }
        C10641at atVar = new C10641at();
        f36154h.put(str, atVar);
        return atVar;
    }

    /* renamed from: b */
    public ArrayList<Point> m36516b() {
        return this.f36157e;
    }

    /* renamed from: c */
    public ArrayList<LabelSearch.SubclassBean> m36511c() {
        ArrayList<LabelSearch.SubclassBean> arrayList = new ArrayList<>();
        for (int i = 0; i < this.f36157e.size(); i++) {
            arrayList.add(this.f36156d.get(this.f36157e.get(i).x).getSubclass().get(this.f36157e.get(i).y));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m36523a(int i) {
        this.f36155c = i;
    }

    /* renamed from: d */
    public int m36507d() {
        return this.f36155c;
    }

    /* renamed from: a */
    public void m36517a(ArrayList<LabelSearch> arrayList) {
        this.f36156d = arrayList;
        try {
            m36496m();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    public ArrayList<LabelSearch> m36504e() {
        return this.f36156d;
    }

    /* renamed from: b */
    public void m36512b(ArrayList<LabelSearch.SubclassBean> arrayList) {
        m36501h();
        if (arrayList != null && arrayList.size() > 0) {
            for (int i = 0; i < this.f36156d.size(); i++) {
                ArrayList<LabelSearch.SubclassBean> subclass = this.f36156d.get(i).getSubclass();
                for (int i2 = 0; i2 < subclass.size(); i2++) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (arrayList.get(i3).getId() == subclass.get(i2).getId()) {
                            this.f36157e.add(new Point(i, i2));
                        }
                    }
                }
            }
            for (int i4 = 0; i4 < this.f36157e.size(); i4++) {
                Point point = this.f36157e.get(i4);
                this.f36156d.get(point.x).setChecked(true);
                this.f36156d.get(point.x).getSubclass().get(point.y).setSelected(true);
            }
        }
    }

    /* renamed from: b */
    public void m36513b(String str) {
        m36501h();
        String[] split = str.split(C16737c.f52602r);
        for (int i = 0; i < this.f36156d.size(); i++) {
            ArrayList<LabelSearch.SubclassBean> subclass = this.f36156d.get(i).getSubclass();
            for (int i2 = 0; i2 < subclass.size(); i2++) {
                for (String str2 : split) {
                    if (TextUtils.equals(subclass.get(i2).getName(), str2)) {
                        this.f36156d.get(i).getSubclass().get(i2).setSelected(true);
                        this.f36157e.add(new Point(i, i2));
                    }
                }
            }
        }
        for (int i3 = 0; i3 < this.f36157e.size(); i3++) {
            Point point = this.f36157e.get(i3);
            this.f36156d.get(point.x).setChecked(true);
            this.f36156d.get(point.x).getSubclass().get(point.y).setSelected(true);
        }
    }

    /* renamed from: f */
    public void m36503f() {
        this.f36156d.clear();
        this.f36157e.clear();
    }

    /* renamed from: g */
    public void m36502g() {
        this.f36156d.clear();
    }

    /* renamed from: l */
    private void m36497l() {
        this.f36157e.clear();
    }

    /* renamed from: h */
    public void m36501h() {
        for (int i = 0; i < this.f36157e.size(); i++) {
            Point point = this.f36157e.get(i);
            this.f36156d.get(point.x).setChecked(false);
            this.f36156d.get(point.x).getSubclass().get(point.y).setSelected(false);
        }
        m36497l();
    }

    /* renamed from: a */
    public void m36519a(Search search) {
        m36501h();
        List<Search.TagIdBean> tagId = search.getTagId();
        if (tagId != null) {
            for (int i = 0; i < this.f36156d.size(); i++) {
                for (int i2 = 0; i2 < tagId.size(); i2++) {
                    if (this.f36156d.get(i) != null && this.f36156d.get(i).getPid() == tagId.get(i2).getPid()) {
                        ArrayList<LabelSearch.SubclassBean> subclass = this.f36156d.get(i).getSubclass();
                        for (int i3 = 0; i3 < subclass.size(); i3++) {
                            if (subclass.get(i3).getId() == tagId.get(i2).getId()) {
                                this.f36156d.get(i).setChecked(true);
                                this.f36156d.get(i).getSubclass().get(i3).setSelected(true);
                                this.f36157e.add(new Point(i, i3));
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public String m36500i() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.f36157e.size(); i++) {
            Point point = this.f36157e.get(i);
            sb.append(this.f36156d.get(point.x).getSubclass().get(point.y).getName());
            if (i != this.f36157e.size() - 1) {
                sb.append("/");
            }
        }
        return sb.toString();
    }

    /* renamed from: m */
    private void m36496m() {
        int i;
        if (this.f36156d.size() > 1) {
            LabelSearch labelSearch = null;
            int i2 = -1;
            for (int i3 = 0; i3 < this.f36156d.size(); i3++) {
                int pid = this.f36156d.get(i3).getPid();
                if (pid == -1) {
                    labelSearch = this.f36156d.get(i3);
                }
                if (pid == 9999) {
                    i2 = i3;
                }
            }
            if (i2 != -1) {
                this.f36156d.remove(i2);
            }
            if (labelSearch != null) {
                ArrayList<LabelSearch.SubclassBean> subclass = labelSearch.getSubclass();
                for (int i4 = 0; i4 < this.f36156d.size(); i4++) {
                    LabelSearch labelSearch2 = this.f36156d.get(i4);
                    if (labelSearch != labelSearch2) {
                        ArrayList<LabelSearch.SubclassBean> subclass2 = labelSearch2.getSubclass();
                        for (int i5 = 0; i5 < subclass2.size(); i5 = i + 1) {
                            LabelSearch.SubclassBean subclassBean = subclass2.get(i5);
                            i = i5;
                            for (int i6 = 0; i6 < subclass.size(); i6++) {
                                if (subclassBean.getId() == subclass.get(i6).getId()) {
                                    subclass2.remove(i);
                                    i--;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public boolean m36499j() {
        return this.f36157e.size() > this.f36155c - 1;
    }

    /* renamed from: a */
    public void m36522a(int i, int i2) {
        if (i == 1) {
            EventBus.getDefault().post(new SearchEvent(1001));
        } else if (i == 2) {
            EventBus.getDefault().post(new SearchEvent(1002, i2));
        }
    }

    /* renamed from: b */
    public Point m36515b(int i) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= this.f36157e.size()) {
                break;
            }
            Point point = this.f36157e.get(i3);
            i4 += this.f36156d.get(point.x).getSubclass().get(point.y).getName().length() + 1;
            if (i4 > i) {
                i2 = i3;
                break;
            }
            i3++;
        }
        return this.f36157e.get(i2);
    }

    /* renamed from: c */
    private int m36510c(int i) {
        Point b = m36515b(i);
        int indexOf = this.f36157e.indexOf(b);
        m36509c(b);
        String d = m36506d(indexOf);
        if (indexOf == this.f36157e.size()) {
            return d.length();
        }
        if (indexOf == 0) {
            return 0;
        }
        return d.length() - 1;
    }

    /* renamed from: a */
    public void m36520a(EditText editText) {
        if (this.f36157e.size() > 0) {
            int c = m36510c(editText.getSelectionStart());
            editText.setText(m36500i());
            editText.setSelection(c);
        }
    }

    /* renamed from: d */
    private String m36506d(int i) {
        StringBuilder sb = new StringBuilder();
        if (i >= this.f36157e.size()) {
            i = this.f36157e.size();
        }
        for (int i2 = 0; i2 < i; i2++) {
            Point point = this.f36157e.get(i2);
            sb.append(this.f36156d.get(point.x).getSubclass().get(point.y).getName());
            if (i2 != this.f36157e.size() - 1) {
                sb.append("/");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m36521a(Point point) {
        if (m36505d(point)) {
            LabelSearch.SubclassBean subclassBean = this.f36156d.get(point.x).getSubclass().get(point.y);
            boolean isSelected = subclassBean.isSelected();
            subclassBean.setSelected(!isSelected);
            if (isSelected) {
                m36509c(point);
            } else {
                m36514b(point);
            }
        }
    }

    /* renamed from: b */
    private void m36514b(Point point) {
        if (m36505d(point)) {
            this.f36157e.add(point);
            this.f36156d.get(point.x).setChecked(true);
            this.f36156d.get(point.x).getSubclass().get(point.y).setSelected(true);
        }
    }

    /* renamed from: c */
    private void m36509c(Point point) {
        if (m36505d(point)) {
            for (int i = 0; i < this.f36157e.size() && point.x != this.f36157e.get(i).x; i++) {
                this.f36156d.get(point.x).setChecked(false);
            }
            this.f36157e.remove(point);
            this.f36156d.get(point.x).getSubclass().get(point.y).setSelected(false);
        }
    }

    /* renamed from: d */
    private boolean m36505d(Point point) {
        return point.x < this.f36156d.size() && point.y < this.f36156d.get(point.x).getSubclass().size();
    }

    /* renamed from: k */
    public static void m36498k() {
        f36152f = true;
        f36153g = null;
    }

    /* renamed from: c */
    public static void m36508c(String str) {
        if (f36154h != null) {
            f36154h.remove(str);
        }
    }
}
