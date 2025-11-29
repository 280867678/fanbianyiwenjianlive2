package com.one.cucumber.utils;

import android.content.Context;
import android.graphics.Point;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CareerBean;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.one.cucumber.utils.i */
/* loaded from: classes4.dex */
public class C10703i {

    /* renamed from: a */
    private ArrayList<CareerBean> f36350a;

    /* renamed from: b */
    private HashMap<String, Point> f36351b;

    /* renamed from: c */
    private Context f36352c;

    public C10703i(Context context) {
        if (this.f36352c == null) {
            this.f36352c = context;
            this.f36351b = new HashMap<>();
            String[] strArr = {m36179a(C8607R.string.career_type1), m36179a(C8607R.string.career_type2), m36179a(C8607R.string.career_type3), m36179a(C8607R.string.career_type4), m36179a(C8607R.string.career_type5), m36179a(C8607R.string.career_type6), m36179a(C8607R.string.career_type7), m36179a(C8607R.string.career_type8), m36179a(C8607R.string.career_type9), m36179a(C8607R.string.career_type10), m36179a(C8607R.string.career_type11)};
            r0[0][0] = m36179a(C8607R.string.career_type1_child1);
            r0[0][1] = m36179a(C8607R.string.career_type1_child2);
            r0[0][2] = m36179a(C8607R.string.career_type1_child3);
            r0[0][3] = m36179a(C8607R.string.career_type1_child4);
            this.f36351b.put("1", new Point(0, 0));
            this.f36351b.put("2", new Point(0, 1));
            this.f36351b.put("3", new Point(0, 2));
            this.f36351b.put("4", new Point(0, 3));
            r0[1][0] = m36179a(C8607R.string.career_type2_child1);
            r0[1][1] = m36179a(C8607R.string.career_type2_child2);
            r0[1][2] = m36179a(C8607R.string.career_type2_child3);
            r0[1][3] = m36179a(C8607R.string.career_type2_child4);
            r0[1][4] = m36179a(C8607R.string.career_type2_child5);
            r0[1][5] = m36179a(C8607R.string.career_type2_child6);
            r0[1][6] = m36179a(C8607R.string.career_type2_child7);
            this.f36351b.put("5", new Point(1, 0));
            this.f36351b.put(AbstractC8888a.f28876f, new Point(1, 1));
            this.f36351b.put("7", new Point(1, 2));
            this.f36351b.put(AbstractC8888a.f28878h, new Point(1, 3));
            this.f36351b.put(AbstractC8888a.f28879i, new Point(1, 4));
            this.f36351b.put("10", new Point(1, 5));
            this.f36351b.put(AbstractC8888a.f28881k, new Point(1, 6));
            r0[2][0] = m36179a(C8607R.string.career_type3_child1);
            r0[2][1] = m36179a(C8607R.string.career_type3_child2);
            r0[2][2] = m36179a(C8607R.string.career_type3_child3);
            r0[2][3] = m36179a(C8607R.string.career_type3_child4);
            r0[2][4] = m36179a(C8607R.string.career_type3_child5);
            r0[2][5] = m36179a(C8607R.string.career_type3_child6);
            this.f36351b.put(AbstractC8888a.f28882l, new Point(2, 0));
            this.f36351b.put("13", new Point(2, 1));
            this.f36351b.put("14", new Point(2, 2));
            this.f36351b.put(ConstantUtils.DEFAULT_CHARACTER_LIMIT, new Point(2, 3));
            this.f36351b.put("16", new Point(2, 4));
            this.f36351b.put(C8915i.f29290d, new Point(2, 5));
            r0[3][0] = m36179a(C8607R.string.career_type4_child1);
            r0[3][1] = m36179a(C8607R.string.career_type4_child2);
            r0[3][2] = m36179a(C8607R.string.career_type4_child3);
            r0[3][3] = m36179a(C8607R.string.career_type4_child4);
            this.f36351b.put("18", new Point(3, 0));
            this.f36351b.put("19", new Point(3, 1));
            this.f36351b.put(AbstractC8888a.f28883m, new Point(3, 2));
            this.f36351b.put("21", new Point(3, 3));
            r0[4][0] = m36179a(C8607R.string.career_type5_child1);
            r0[4][1] = m36179a(C8607R.string.career_type5_child2);
            r0[4][2] = m36179a(C8607R.string.career_type5_child3);
            r0[4][3] = m36179a(C8607R.string.career_type5_child4);
            r0[4][4] = m36179a(C8607R.string.career_type5_child5);
            r0[4][5] = m36179a(C8607R.string.career_type5_child6);
            r0[4][6] = m36179a(C8607R.string.career_type5_child7);
            r0[4][7] = m36179a(C8607R.string.career_type5_child8);
            r0[4][8] = m36179a(C8607R.string.career_type5_child9);
            r0[4][9] = m36179a(C8607R.string.career_type5_child10);
            r0[4][10] = m36179a(C8607R.string.career_type5_child11);
            r0[4][11] = m36179a(C8607R.string.career_type5_child12);
            this.f36351b.put("22", new Point(4, 0));
            this.f36351b.put("23", new Point(4, 1));
            this.f36351b.put("24", new Point(4, 2));
            this.f36351b.put("25", new Point(4, 3));
            this.f36351b.put("26", new Point(4, 4));
            this.f36351b.put("27", new Point(4, 5));
            this.f36351b.put("28", new Point(4, 6));
            this.f36351b.put("29", new Point(4, 7));
            this.f36351b.put(ConstantUtils.CAR_TIMES_30, new Point(4, 8));
            this.f36351b.put("31", new Point(4, 9));
            this.f36351b.put("32", new Point(4, 10));
            this.f36351b.put("33", new Point(4, 11));
            r0[5][0] = m36179a(C8607R.string.career_type6_child1);
            r0[5][1] = m36179a(C8607R.string.career_type6_child2);
            r0[5][2] = m36179a(C8607R.string.career_type6_child3);
            r0[5][3] = m36179a(C8607R.string.career_type6_child4);
            this.f36351b.put("34", new Point(5, 0));
            this.f36351b.put("35", new Point(5, 1));
            this.f36351b.put("36", new Point(5, 2));
            this.f36351b.put("37", new Point(5, 3));
            r0[6][0] = m36179a(C8607R.string.career_type7_child1);
            r0[6][1] = m36179a(C8607R.string.career_type7_child2);
            r0[6][2] = m36179a(C8607R.string.career_type7_child3);
            r0[6][3] = m36179a(C8607R.string.career_type7_child4);
            r0[6][4] = m36179a(C8607R.string.career_type7_child5);
            r0[6][5] = m36179a(C8607R.string.career_type7_child6);
            r0[6][6] = m36179a(C8607R.string.career_type7_child7);
            r0[6][7] = m36179a(C8607R.string.career_type7_child8);
            this.f36351b.put("38", new Point(6, 0));
            this.f36351b.put("39", new Point(6, 1));
            this.f36351b.put("40", new Point(6, 2));
            this.f36351b.put("41", new Point(6, 3));
            this.f36351b.put("42", new Point(6, 4));
            this.f36351b.put("43", new Point(6, 5));
            this.f36351b.put("44", new Point(6, 6));
            this.f36351b.put("45", new Point(6, 7));
            r0[7][0] = m36179a(C8607R.string.career_type8_child1);
            r0[7][1] = m36179a(C8607R.string.career_type8_child2);
            r0[7][2] = m36179a(C8607R.string.career_type8_child3);
            r0[7][3] = m36179a(C8607R.string.career_type8_child4);
            r0[7][4] = m36179a(C8607R.string.career_type8_child5);
            this.f36351b.put("46", new Point(7, 0));
            this.f36351b.put("47", new Point(7, 1));
            this.f36351b.put("48", new Point(7, 2));
            this.f36351b.put("49", new Point(7, 3));
            this.f36351b.put("50", new Point(7, 4));
            r0[8][0] = m36179a(C8607R.string.career_type9_child1);
            r0[8][1] = m36179a(C8607R.string.career_type9_child2);
            r0[8][2] = m36179a(C8607R.string.career_type9_child3);
            this.f36351b.put("51", new Point(8, 0));
            this.f36351b.put("52", new Point(8, 1));
            this.f36351b.put("53", new Point(8, 2));
            r0[9][0] = m36179a(C8607R.string.career_type10_child1);
            r0[9][1] = m36179a(C8607R.string.career_type10_child2);
            r0[9][2] = m36179a(C8607R.string.career_type10_child3);
            this.f36351b.put("54", new Point(9, 0));
            this.f36351b.put("55", new Point(9, 1));
            this.f36351b.put("56", new Point(9, 2));
            String[][] strArr2 = {new String[4], new String[7], new String[6], new String[4], new String[12], new String[4], new String[8], new String[5], new String[3], new String[3], new String[7]};
            strArr2[10][0] = m36179a(C8607R.string.career_type11_child1);
            strArr2[10][1] = m36179a(C8607R.string.career_type11_child2);
            strArr2[10][2] = m36179a(C8607R.string.career_type11_child3);
            strArr2[10][3] = m36179a(C8607R.string.career_type11_child4);
            strArr2[10][4] = m36179a(C8607R.string.career_type11_child5);
            strArr2[10][5] = m36179a(C8607R.string.career_type11_child6);
            strArr2[10][6] = m36179a(C8607R.string.career_type11_child7);
            this.f36351b.put("57", new Point(10, 0));
            this.f36351b.put("58", new Point(10, 1));
            this.f36351b.put("59", new Point(10, 2));
            this.f36351b.put("60", new Point(10, 3));
            this.f36351b.put("61", new Point(10, 4));
            this.f36351b.put("62", new Point(10, 5));
            this.f36351b.put("63", new Point(10, 6));
            this.f36350a = new ArrayList<>();
            for (int i = 0; i < strArr.length; i++) {
                CareerBean careerBean = new CareerBean();
                careerBean.setName(strArr[i]);
                ArrayList<CareerBean.CareerChildBean> arrayList = new ArrayList<>();
                for (int i2 = 0; i2 < strArr2[i].length; i2++) {
                    CareerBean.CareerChildBean careerChildBean = new CareerBean.CareerChildBean();
                    careerChildBean.setName(strArr2[i][i2]);
                    arrayList.add(careerChildBean);
                }
                careerBean.setCareerChildBeans(arrayList);
                this.f36350a.add(careerBean);
            }
            return;
        }
        throw new RuntimeException();
    }

    /* renamed from: a */
    private String m36179a(int i) {
        return this.f36352c.getString(i);
    }

    /* renamed from: a */
    public ArrayList<CareerBean> m36180a() {
        return this.f36350a;
    }

    /* renamed from: a */
    public String m36177a(String str) {
        Point point = this.f36351b.get(str);
        if (point == null) {
            return null;
        }
        return this.f36350a.get(point.x).getCareerChildBeans().get(point.y).getName();
    }

    /* renamed from: a */
    public String m36178a(Point point) {
        for (Map.Entry<String, Point> entry : this.f36351b.entrySet()) {
            if (entry.getValue().equals(point)) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m36175b(String str) {
        Point point = this.f36351b.get(str);
        if (point != null) {
            this.f36350a.get(point.x).getCareerChildBeans().get(point.y).setSelect(true);
        }
    }

    /* renamed from: c */
    public Point m36174c(String str) {
        return this.f36351b.get(str);
    }

    /* renamed from: b */
    public void m36176b() {
        this.f36350a = null;
        this.f36351b = null;
        this.f36352c = null;
    }
}
