package com.slzhibo.library.ui.fragment.ml;

import android.view.View;
import android.view.View.OnClickListener;
import com.slzhibo.library.utils.live.RTCController;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_-kRhE-9Cu6n4 implements OnClickListener {
    public static final /* synthetic */ -$$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_-kRhE-9Cu6n4 INSTANCE = new -$$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_-kRhE-9Cu6n4();

    private /* synthetic */ -$$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_-kRhE-9Cu6n4() {
    }

    public final void onClick(View view) {
        RTCController.getInstance().switchWindow();
    }
}
