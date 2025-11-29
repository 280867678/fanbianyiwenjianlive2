package co.tinode.tinodesdk;

import android.app.Activity;
import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes2.dex */
public class ActivityManager {
    private static Stack<Activity> mActivityStack;
    private static ActivityManager mInstance;
    private Activity activityTmp;

    private ActivityManager() {
        mActivityStack = new Stack<>();
    }

    public static ActivityManager getActivityManager() {
        if (mInstance == null) {
            mInstance = new ActivityManager();
        }
        return mInstance;
    }

    public void pushActivity(Activity activity) {
        if (mActivityStack == null) {
            mActivityStack = new Stack<>();
        }
        mActivityStack.push(activity);
    }

    public Activity peekActivity() {
        Stack<Activity> stack = mActivityStack;
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        return mActivityStack.peek();
    }

    public void popActivity(Activity activity) {
        Stack<Activity> stack = mActivityStack;
        if (stack != null && !stack.isEmpty()) {
            this.activityTmp = mActivityStack.pop();
        }
        Stack<Activity> stack2 = mActivityStack;
        if (stack2 != null && stack2.isEmpty()) {
            mInstance = null;
        }
        if (activity != null) {
            activity.finish();
        }
    }

    public void popActivity(Class<? extends Activity> cls) {
        Iterator<Activity> it2 = mActivityStack.iterator();
        while (it2.hasNext()) {
            Activity next = it2.next();
            if (next != null && next.getClass().equals(cls)) {
                next.finish();
                return;
            }
        }
    }

    public void removeAll() {
        Iterator<Activity> it2 = mActivityStack.iterator();
        while (true) {
            if (it2.hasNext()) {
                Activity next = it2.next();
                if (next != null) {
                    next.finish();
                    break;
                }
            } else {
                break;
            }
        }
        Activity activity = this.activityTmp;
        if (activity != null) {
            activity.finish();
        }
    }
}
