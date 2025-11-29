package com.one.tomato.mvp.ui.login.impl;

import com.one.tomato.entity.db.CountryDB;
import com.one.tomato.mvp.base.view.IBaseView;
import java.util.ArrayList;

/* compiled from: ICountryCodeContact.kt */
/* loaded from: classes3.dex */
public interface ICountryCodeContact$ICountryCodeView extends IBaseView {
    void handleCountryListFromDB(ArrayList<CountryDB> arrayList);

    void handleCountryListFromServer(ArrayList<CountryDB> arrayList);
}
