package com.one.tomato.mvp.p080ui.peripheral.view;

import android.text.TextUtils;
import com.one.tomato.entity.ProvinceBean;
import com.one.tomato.entity.p079db.CityDBean;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.utils.DBUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.anko.Async;
import org.jetbrains.anko.AsyncKt;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.peripheral.view.CityChooseActivity$initCity$1 */
/* compiled from: CityChooseActivity.kt */
public final class CityChooseActivity$initCity$1 extends Lambda implements Function1<Async<CityChooseActivity>, Unit> {
    final /* synthetic */ CityChooseActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CityChooseActivity$initCity$1(CityChooseActivity cityChooseActivity) {
        super(1);
        this.this$0 = cityChooseActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Async<CityChooseActivity> ankoAsyncContext) {
        invoke(ankoAsyncContext);
        return Unit.INSTANCE;
    }

    public final void invoke(Async<CityChooseActivity> ankoAsyncContext) {
        String str;
        Intrinsics.checkParameterIsNotNull(ankoAsyncContext, "$receiver");
        ArrayList<ProvinceBean> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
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
        arrayList.addAll((ArrayList) BaseApplication.getGson().fromJson(sb.toString(), new CityChooseActivity$initCity$1$list$1().getType()));
        if (!arrayList.isEmpty()) {
            for (ProvinceBean provinceBean : arrayList) {
                ArrayList<CityDBean> cityList = provinceBean.getCityList();
                if (!(cityList == null || cityList.isEmpty())) {
                    arrayList2.addAll(provinceBean.getCityList());
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            this.this$0.countryDBList.addAll(arrayList2);
            DBUtil.saveCityList(this.this$0.countryDBList);
            AsyncKt.uiThread(ankoAsyncContext, new Function1<CityChooseActivity, Unit>(this) {
                /* class com.one.tomato.mvp.p080ui.peripheral.view.CityChooseActivity$initCity$1.C24682 */
                final /* synthetic */ CityChooseActivity$initCity$1 this$0;

                {
                    this.this$0 = r1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CityChooseActivity cityChooseActivity) {
                    invoke(cityChooseActivity);
                    return Unit.INSTANCE;
                }

                public final void invoke(CityChooseActivity cityChooseActivity) {
                    Intrinsics.checkParameterIsNotNull(cityChooseActivity, "it");
                    CityChooseActivity cityChooseActivity2 = this.this$0.this$0;
                    cityChooseActivity2.updateData(cityChooseActivity2.countryDBList);
                }
            });
        }
    }
}
