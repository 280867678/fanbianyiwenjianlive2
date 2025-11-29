package com.facebook.stetho.inspector.elements.android;

import android.app.Activity;
import android.app.Application;
import android.view.View;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;
import com.facebook.stetho.inspector.elements.NodeType;
import com.facebook.stetho.inspector.elements.android.window.WindowRootViewCompat;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

final class ApplicationDescriptor extends AbstractChainedDescriptor<Application> {
    private final ActivityTracker mActivityTracker = ActivityTracker.get();
    private final Map<Application, ApplicationDescriptor$ElementContext> mElementToContextMap = Collections.synchronizedMap(new IdentityHashMap());

    ApplicationDescriptor() {
    }

    private ApplicationDescriptor$ElementContext getContext(Application application) {
        return (ApplicationDescriptor$ElementContext) this.mElementToContextMap.get(application);
    }

    protected void onHook(Application application) {
        ApplicationDescriptor$ElementContext applicationDescriptor$ElementContext = new ApplicationDescriptor$ElementContext(this);
        applicationDescriptor$ElementContext.hook(application);
        this.mElementToContextMap.put(application, applicationDescriptor$ElementContext);
    }

    protected void onUnhook(Application application) {
        ((ApplicationDescriptor$ElementContext) this.mElementToContextMap.remove(application)).unhook();
    }

    protected NodeType onGetNodeType(Application application) {
        return NodeType.ELEMENT_NODE;
    }

    protected void onGetChildren(Application application, Accumulator<Object> accumulator) {
        List activitiesList = getContext(application).getActivitiesList();
        for (int size = activitiesList.size() - 1; size >= 0; size--) {
            Activity activity = (Activity) ((WeakReference) activitiesList.get(size)).get();
            if (activity != null) {
                accumulator.store(activity);
            }
        }
        storeWindowIfNeeded(application, accumulator, activitiesList);
    }

    private void storeWindowIfNeeded(Application application, Accumulator<Object> accumulator, List<WeakReference<Activity>> list) {
        for (View view : WindowRootViewCompat.get(application).getRootViews()) {
            if (!isDecorViewOfActivity(view, list)) {
                accumulator.store(view);
            }
        }
    }

    private static boolean isDecorViewOfActivity(View view, List<WeakReference<Activity>> list) {
        Util.throwIfNull(list);
        for (WeakReference weakReference : list) {
            Activity activity = (Activity) weakReference.get();
            if (activity != null) {
                if (activity.getWindow().getDecorView() == view) {
                    return true;
                }
            }
        }
        return null;
    }
}
