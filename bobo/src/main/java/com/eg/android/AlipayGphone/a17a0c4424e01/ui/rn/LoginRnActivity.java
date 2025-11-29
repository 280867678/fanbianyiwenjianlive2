package com.eg.android.AlipayGphone.a17a0c4424e01.ui.rn;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.react.ReactActivity;
import com.facebook.react.ReactActivityDelegate;
import javax.annotation.Nullable;

public class LoginRnActivity extends ReactActivity {
    /* access modifiers changed from: protected */
    @Override // com.facebook.react.ReactActivity
    @Nullable
    public String getMainComponentName() {
        return "loginActivity";
    }

    @Override // com.facebook.react.ReactActivity, android.support.v4.app.FragmentActivity
    public void onBackPressed() {
        finish();
    }

    public static class CustomActivityDelegate extends ReactActivityDelegate {
        private static final String ACTION_TYPE = "actionType";
        private static final String JUMP_TYPE = "jumpType";
        @Nullable
        private final Activity mActivity;
        private Bundle mInitialProps = null;

        public CustomActivityDelegate(Activity activity, String str) {
            super(activity, str);
            this.mActivity = activity;
        }

        /* access modifiers changed from: protected */
        @Override // com.facebook.react.ReactActivityDelegate
        public void onCreate(Bundle bundle) {
            this.mInitialProps = new Bundle();
            this.mInitialProps.putString(ACTION_TYPE, "login");
            this.mInitialProps.putString(JUMP_TYPE, "activity");
            super.onCreate(bundle);
        }

        /* access modifiers changed from: protected */
        @Override // com.facebook.react.ReactActivityDelegate
        public Bundle getLaunchOptions() {
            return this.mInitialProps;
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.facebook.react.ReactActivity
    public ReactActivityDelegate createReactActivityDelegate() {
        return new CustomActivityDelegate(this, getMainComponentName());
    }
}
