package com.seven.movie.user.mvp.p113ui.activity;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.AgreeMentActivity */
/* loaded from: classes6.dex */
public class AgreeMentActivity extends AppCompatActivity {
    @BindView(2131428363)
    StatusBar sbUserTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5753R.C5760layout.activity_vip_service_agreement);
        ButterKnife.bind(this);
        initTitle();
    }

    public void initTitle() {
        this.sbUserTitle.setImmersive(this);
        this.sbUserTitle.setTitleColor(C5753R.C5756color.text_title);
        this.sbUserTitle.setImageResId(C5753R.mipmap.common_nav_back_black);
        this.sbUserTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$AgreeMentActivity$ez3tpVY0Bm0v9Bj762h5VEpL3rM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AgreeMentActivity.this.lambda$initTitle$0$AgreeMentActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initTitle$0$AgreeMentActivity(View view) {
        finish();
    }
}
