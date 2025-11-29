package org.fourthline.cling.support.shared;

import java.awt.Component;

/* loaded from: classes11.dex */
public interface View<P> {
    Component asUIComponent();

    void setPresenter(P p);
}
