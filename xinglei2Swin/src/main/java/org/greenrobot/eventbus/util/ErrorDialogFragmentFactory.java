package org.greenrobot.eventbus.util;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.os.Bundle;
import java.io.Serializable;

public abstract class ErrorDialogFragmentFactory<T> {
    protected final ErrorDialogConfig config;

    @TargetApi(11)
    public static class Honeycomb extends ErrorDialogFragmentFactory<Fragment> {
        public Honeycomb(ErrorDialogConfig errorDialogConfig) {
            super(errorDialogConfig);
        }

        protected Fragment createErrorFragment(ThrowableFailureEvent throwableFailureEvent, Bundle bundle) {
            throwableFailureEvent = new org.greenrobot.eventbus.util.ErrorDialogFragments.Honeycomb();
            throwableFailureEvent.setArguments(bundle);
            return throwableFailureEvent;
        }
    }

    public static class Support extends ErrorDialogFragmentFactory<androidx.fragment.app.Fragment> {
        public Support(ErrorDialogConfig errorDialogConfig) {
            super(errorDialogConfig);
        }

        protected androidx.fragment.app.Fragment createErrorFragment(ThrowableFailureEvent throwableFailureEvent, Bundle bundle) {
            throwableFailureEvent = new org.greenrobot.eventbus.util.ErrorDialogFragments.Support();
            throwableFailureEvent.setArguments(bundle);
            return throwableFailureEvent;
        }
    }

    protected abstract T createErrorFragment(ThrowableFailureEvent throwableFailureEvent, Bundle bundle);

    protected ErrorDialogFragmentFactory(ErrorDialogConfig errorDialogConfig) {
        this.config = errorDialogConfig;
    }

    protected T prepareErrorFragment(ThrowableFailureEvent throwableFailureEvent, boolean z, Bundle bundle) {
        if (throwableFailureEvent.isSuppressErrorUi()) {
            return null;
        }
        if (bundle != null) {
            bundle = (Bundle) bundle.clone();
        } else {
            bundle = new Bundle();
        }
        String str = ErrorDialogManager.KEY_TITLE;
        if (!bundle.containsKey(str)) {
            bundle.putString(str, getTitleFor(throwableFailureEvent, bundle));
        }
        str = ErrorDialogManager.KEY_MESSAGE;
        if (!bundle.containsKey(str)) {
            bundle.putString(str, getMessageFor(throwableFailureEvent, bundle));
        }
        str = ErrorDialogManager.KEY_FINISH_AFTER_DIALOG;
        if (!bundle.containsKey(str)) {
            bundle.putBoolean(str, z);
        }
        z = ErrorDialogManager.KEY_EVENT_TYPE_ON_CLOSE;
        if (!bundle.containsKey(z)) {
            Serializable serializable = this.config.defaultEventTypeOnDialogClosed;
            if (serializable != null) {
                bundle.putSerializable(z, serializable);
            }
        }
        z = ErrorDialogManager.KEY_ICON_ID;
        if (!bundle.containsKey(z)) {
            int i = this.config.defaultDialogIconId;
            if (i != 0) {
                bundle.putInt(z, i);
            }
        }
        return createErrorFragment(throwableFailureEvent, bundle);
    }

    protected String getTitleFor(ThrowableFailureEvent throwableFailureEvent, Bundle bundle) {
        throwableFailureEvent = this.config;
        return throwableFailureEvent.resources.getString(throwableFailureEvent.defaultTitleId);
    }

    protected String getMessageFor(ThrowableFailureEvent throwableFailureEvent, Bundle bundle) {
        return this.config.resources.getString(this.config.getMessageIdForThrowable(throwableFailureEvent.throwable));
    }
}
