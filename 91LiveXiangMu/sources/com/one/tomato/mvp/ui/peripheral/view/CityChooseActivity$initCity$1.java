package com.one.tomato.mvp.ui.peripheral.view;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.one.tomato.entity.ProvinceBean;
import com.one.tomato.entity.db.CityDBean;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.utils.DBUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.anko.AnkoAsyncContext;
import org.jetbrains.anko.AsyncKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CityChooseActivity.kt */
/* loaded from: classes3.dex */
public final class CityChooseActivity$initCity$1 extends Lambda implements Function1<AnkoAsyncContext<CityChooseActivity>, Unit> {
    final /* synthetic */ CityChooseActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CityChooseActivity$initCity$1(CityChooseActivity cityChooseActivity) {
        super(1);
        this.this$0 = cityChooseActivity;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CityChooseActivity.kt */
    /* renamed from: com.one.tomato.mvp.ui.peripheral.view.CityChooseActivity$initCity$1$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass2 extends Lambda implements Function1<CityChooseActivity, Unit> {
        AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CityChooseActivity cityChooseActivity) {
            invoke2(cityChooseActivity);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(CityChooseActivity it2) {
            ArrayList arrayList;
            Intrinsics.checkParameterIsNotNull(it2, "it");
            CityChooseActivity cityChooseActivity = CityChooseActivity$initCity$1.this.this$0;
            arrayList = cityChooseActivity.countryDBList;
            cityChooseActivity.updateData(arrayList);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AnkoAsyncContext<CityChooseActivity> ankoAsyncContext) {
        invoke2(ankoAsyncContext);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(AnkoAsyncContext<CityChooseActivity> receiver) {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
        ArrayList<ProvinceBean> arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.this$0.getAssets().open("city.json")));
        StringBuilder sb = new StringBuilder();
        for (String readLine = bufferedReader.readLine(); !TextUtils.isEmpty(readLine); readLine = bufferedReader.readLine()) {
            if (readLine != null) {
                int length = readLine.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = readLine.charAt(!z ? i : length) <= ' ';
                    if (!z) {
                        if (!z2) {
                            z = true;
                        } else {
                            i++;
                        }
                    } else if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                }
                str = readLine.subSequence(i, length + 1).toString();
            } else {
                str = null;
            }
            sb.append(str);
        }
        arrayList3.addAll((ArrayList) BaseApplication.getGson().fromJson(sb.toString(), new TypeToken<ArrayList<ProvinceBean>>() { // from class: com.one.tomato.mvp.ui.peripheral.view.CityChooseActivity$initCity$1$list$1
        }.getType()));
        if (!arrayList3.isEmpty()) {
            for (ProvinceBean provinceBean : arrayList3) {
                ArrayList<CityDBean> cityList = provinceBean.getCityList();
                if (!(cityList == null || cityList.isEmpty())) {
                    arrayList4.addAll(provinceBean.getCityList());
                }
            }
        }
        if (!arrayList4.isEmpty()) {
            arrayList = this.this$0.countryDBList;
            arrayList.addAll(arrayList4);
            arrayList2 = this.this$0.countryDBList;
            DBUtil.saveCityList(arrayList2);
            AsyncKt.uiThread(receiver, new AnonymousClass2());
        }
    }
}
