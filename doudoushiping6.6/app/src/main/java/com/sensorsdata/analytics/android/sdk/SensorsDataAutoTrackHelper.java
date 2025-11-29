package com.sensorsdata.analytics.android.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.GridView;
import android.widget.HeaderViewListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TabHost;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.util.AopUtil;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.util.WindowHelper;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SensorsDataAutoTrackHelper {
    private static HashMap<Integer, Long> eventTimestamp = new HashMap<>();

    private static boolean isDeBounceTrack(Object obj) {
        long currentTimeMillis = System.currentTimeMillis();
        Long l = eventTimestamp.get(Integer.valueOf(obj.hashCode()));
        boolean z = l != null && currentTimeMillis - l.longValue() < 500;
        eventTimestamp.put(Integer.valueOf(obj.hashCode()), Long.valueOf(currentTimeMillis));
        return z;
    }

    private static void traverseView(String str, ViewGroup viewGroup) {
        try {
            if (!TextUtils.isEmpty(str) && viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    childAt.setTag(C11574R.C11575id.sensors_analytics_tag_view_fragment_name, str);
                    if ((childAt instanceof ViewGroup) && !(childAt instanceof ListView) && !(childAt instanceof GridView) && !(childAt instanceof Spinner) && !(childAt instanceof RadioGroup)) {
                        traverseView(str, (ViewGroup) childAt);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private static boolean isFragment(Object obj) {
        Class<?> cls;
        Class<?> cls2;
        if (obj == null) {
            return false;
        }
        Class<?> cls3 = null;
        try {
            cls = Class.forName("android.app.Fragment");
        } catch (Exception unused) {
            cls = null;
        }
        try {
            cls2 = Class.forName("android.support.v4.app.Fragment");
        } catch (Exception unused2) {
            cls2 = null;
        }
        try {
            cls3 = Class.forName("androidx.fragment.app.Fragment");
        } catch (Exception unused3) {
        }
        if (cls2 == null && cls3 == null && cls == null) {
            return false;
        }
        if (cls2 != null) {
            try {
                if (cls2.isInstance(obj)) {
                    return true;
                }
            } catch (Exception unused4) {
            }
        }
        if (cls3 != null && cls3.isInstance(obj)) {
            return true;
        }
        if (cls != null) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static void onFragmentViewCreated(Object obj, View view, Bundle bundle) {
        try {
            if (isFragment(obj)) {
                String name = obj.getClass().getName();
                view.setTag(C11574R.C11575id.sensors_analytics_tag_view_fragment_name, name);
                if (view instanceof ViewGroup) {
                    traverseView(name, (ViewGroup) view);
                }
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public static void trackRN(Object obj, int i, int i2, boolean z) {
        Method method;
        Object invoke;
        try {
            if (SensorsDataAPI.sharedInstance().isReactNativeAutoTrackEnabled() && SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AopConstants.ELEMENT_TYPE, "RNView");
                if (!(obj == null || (method = Class.forName("com.facebook.react.uimanager.NativeViewHierarchyManager").getMethod("resolveView", Integer.TYPE)) == null || (invoke = method.invoke(obj, Integer.valueOf(i))) == null)) {
                    View view = (View) invoke;
                    Activity activityFromContext = AopUtil.getActivityFromContext(view.getContext(), view);
                    if (activityFromContext != null) {
                        SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activityFromContext), jSONObject);
                        AopUtil.addViewPathProperties(activityFromContext, view, jSONObject);
                    }
                    if (!(view instanceof CompoundButton)) {
                        if (view instanceof TextView) {
                            TextView textView = (TextView) view;
                            if (!(view instanceof EditText) && !TextUtils.isEmpty(textView.getText())) {
                                jSONObject.put(AopConstants.ELEMENT_CONTENT, textView.getText().toString());
                            }
                        } else if (view instanceof ViewGroup) {
                            String traverseView = AopUtil.traverseView(new StringBuilder(), (ViewGroup) view);
                            if (!TextUtils.isEmpty(traverseView)) {
                                traverseView = traverseView.substring(0, traverseView.length() - 1);
                            }
                            jSONObject.put(AopConstants.ELEMENT_CONTENT, traverseView);
                        }
                    } else {
                        return;
                    }
                }
                SensorsDataAPI.sharedInstance().track(AopConstants.APP_CLICK_EVENT_NAME, jSONObject);
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    private static void trackFragmentAppViewScreen(Object obj) {
        JSONObject trackProperties;
        try {
            if (!SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN) && SensorsDataAPI.sharedInstance().isTrackFragmentAppViewScreenEnabled() && !"com.bumptech.glide.manager.SupportRequestManagerFragment".equals(obj.getClass().getCanonicalName()) && SensorsDataAPI.sharedInstance().isFragmentAutoTrackAppViewScreen(obj.getClass())) {
                JSONObject jSONObject = new JSONObject();
                AopUtil.getScreenNameAndTitleFromFragment(jSONObject, obj, null);
                if ((obj instanceof ScreenAutoTracker) && (trackProperties = ((ScreenAutoTracker) obj).getTrackProperties()) != null) {
                    SensorsDataUtils.mergeJSONObject(trackProperties, jSONObject);
                }
                SensorsDataAPI.sharedInstance().trackViewScreen(SensorsDataUtils.getScreenUrl(obj), jSONObject);
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public static void trackFragmentResume(Object obj) {
        if (!SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN) && SensorsDataAPI.sharedInstance().isTrackFragmentAppViewScreenEnabled() && isFragment(obj)) {
            try {
                Method method = obj.getClass().getMethod("getParentFragment", new Class[0]);
                if (method != null) {
                    Object invoke = method.invoke(obj, new Object[0]);
                    if (invoke == null) {
                        if (!fragmentIsHidden(obj) && fragmentGetUserVisibleHint(obj)) {
                            trackFragmentAppViewScreen(obj);
                        }
                    } else if (!fragmentIsHidden(obj) && fragmentGetUserVisibleHint(obj) && !fragmentIsHidden(invoke) && fragmentGetUserVisibleHint(invoke)) {
                        trackFragmentAppViewScreen(obj);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private static boolean fragmentGetUserVisibleHint(Object obj) {
        try {
            Method method = obj.getClass().getMethod("getUserVisibleHint", new Class[0]);
            if (method != null) {
                return ((Boolean) method.invoke(obj, new Object[0])).booleanValue();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private static boolean fragmentIsHidden(Object obj) {
        try {
            Method method = obj.getClass().getMethod("isHidden", new Class[0]);
            if (method != null) {
                return ((Boolean) method.invoke(obj, new Object[0])).booleanValue();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static void trackFragmentSetUserVisibleHint(Object obj, boolean z) {
        if (!SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN) && SensorsDataAPI.sharedInstance().isTrackFragmentAppViewScreenEnabled() && isFragment(obj)) {
            Object obj2 = null;
            try {
                Method method = obj.getClass().getMethod("getParentFragment", new Class[0]);
                if (method != null) {
                    obj2 = method.invoke(obj, new Object[0]);
                }
            } catch (Exception unused) {
            }
            if (obj2 == null) {
                if (z && fragmentIsResumed(obj) && !fragmentIsHidden(obj)) {
                    trackFragmentAppViewScreen(obj);
                }
            } else if (z && fragmentGetUserVisibleHint(obj2) && fragmentIsResumed(obj) && fragmentIsResumed(obj2) && !fragmentIsHidden(obj) && !fragmentIsHidden(obj2)) {
                trackFragmentAppViewScreen(obj);
            }
        }
    }

    private static boolean fragmentIsResumed(Object obj) {
        try {
            Method method = obj.getClass().getMethod("isResumed", new Class[0]);
            if (method != null) {
                return ((Boolean) method.invoke(obj, new Object[0])).booleanValue();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static void trackOnHiddenChanged(Object obj, boolean z) {
        if (!SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN) && SensorsDataAPI.sharedInstance().isTrackFragmentAppViewScreenEnabled() && isFragment(obj)) {
            Object obj2 = null;
            try {
                Method method = obj.getClass().getMethod("getParentFragment", new Class[0]);
                if (method != null) {
                    obj2 = method.invoke(obj, new Object[0]);
                }
            } catch (Exception unused) {
            }
            if (obj2 == null) {
                if (!z && fragmentIsResumed(obj) && fragmentGetUserVisibleHint(obj)) {
                    trackFragmentAppViewScreen(obj);
                }
            } else if (!z && !fragmentIsHidden(obj2) && fragmentIsResumed(obj) && fragmentIsResumed(obj2) && fragmentGetUserVisibleHint(obj) && fragmentGetUserVisibleHint(obj2)) {
                trackFragmentAppViewScreen(obj);
            }
        }
    }

    public static void trackExpandableListViewOnGroupClick(ExpandableListView expandableListView, View view, int i) {
        Context context;
        if (expandableListView != null && view != null) {
            try {
                if (SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) && (context = expandableListView.getContext()) != null) {
                    String str = null;
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    if (activity == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activity.getClass())) {
                        Object fragmentFromView = AopUtil.getFragmentFromView(expandableListView);
                        if ((fragmentFromView == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) && !AopUtil.isViewIgnored(ExpandableListView.class) && !AopUtil.isViewIgnored(expandableListView)) {
                            JSONObject jSONObject = new JSONObject();
                            AopUtil.addViewPathProperties(activity, view, jSONObject);
                            if (activity != null) {
                                SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activity), jSONObject);
                            }
                            String viewId = AopUtil.getViewId(expandableListView);
                            if (!TextUtils.isEmpty(viewId)) {
                                jSONObject.put(AopConstants.ELEMENT_ID, viewId);
                            }
                            jSONObject.put(AopConstants.ELEMENT_TYPE, "ExpandableListView");
                            if (view instanceof ViewGroup) {
                                try {
                                    str = AopUtil.traverseView(new StringBuilder(), (ViewGroup) view);
                                    if (!TextUtils.isEmpty(str)) {
                                        str = str.substring(0, str.length() - 1);
                                    }
                                } catch (Exception e) {
                                    SALog.printStackTrace(e);
                                }
                            } else {
                                str = AopUtil.getViewText(view);
                            }
                            if (!TextUtils.isEmpty(str)) {
                                jSONObject.put(AopConstants.ELEMENT_CONTENT, str);
                            }
                            if (fragmentFromView != null) {
                                AopUtil.getScreenNameAndTitleFromFragment(jSONObject, fragmentFromView, activity);
                            }
                            JSONObject jSONObject2 = (JSONObject) view.getTag(C11574R.C11575id.sensors_analytics_tag_view_properties);
                            if (jSONObject2 != null) {
                                AopUtil.mergeJSONObject(jSONObject2, jSONObject);
                            }
                            ExpandableListAdapter expandableListAdapter = expandableListView.getExpandableListAdapter();
                            if (expandableListAdapter != null && (expandableListAdapter instanceof SensorsExpandableListViewItemTrackProperties)) {
                                try {
                                    JSONObject sensorsGroupItemTrackProperties = ((SensorsExpandableListViewItemTrackProperties) expandableListAdapter).getSensorsGroupItemTrackProperties(i);
                                    if (sensorsGroupItemTrackProperties != null) {
                                        AopUtil.mergeJSONObject(sensorsGroupItemTrackProperties, jSONObject);
                                    }
                                } catch (JSONException e2) {
                                    SALog.printStackTrace(e2);
                                }
                            }
                            SensorsDataAPI.sharedInstance().track(AopConstants.APP_CLICK_EVENT_NAME, jSONObject);
                        }
                    }
                }
            } catch (Exception e3) {
                SALog.printStackTrace(e3);
            }
        }
    }

    public static void trackExpandableListViewOnChildClick(ExpandableListView expandableListView, View view, int i, int i2) {
        Context context;
        JSONObject sensorsChildItemTrackProperties;
        if (expandableListView != null && view != null) {
            try {
                if (SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) && (context = expandableListView.getContext()) != null) {
                    Activity activityFromContext = AopUtil.getActivityFromContext(context, expandableListView);
                    if (activityFromContext == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) {
                        Object fragmentFromView = AopUtil.getFragmentFromView(expandableListView);
                        if ((fragmentFromView == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) && !AopUtil.isViewIgnored(ExpandableListView.class) && !AopUtil.isViewIgnored(expandableListView) && !AopUtil.isViewIgnored(view)) {
                            JSONObject jSONObject = (JSONObject) view.getTag(C11574R.C11575id.sensors_analytics_tag_view_properties);
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            ExpandableListAdapter expandableListAdapter = expandableListView.getExpandableListAdapter();
                            if (!(expandableListAdapter == null || !(expandableListAdapter instanceof SensorsExpandableListViewItemTrackProperties) || (sensorsChildItemTrackProperties = ((SensorsExpandableListViewItemTrackProperties) expandableListAdapter).getSensorsChildItemTrackProperties(i, i2)) == null)) {
                                AopUtil.mergeJSONObject(sensorsChildItemTrackProperties, jSONObject);
                            }
                            AopUtil.addViewPathProperties(activityFromContext, view, jSONObject);
                            if (activityFromContext != null) {
                                SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activityFromContext), jSONObject);
                            }
                            String viewId = AopUtil.getViewId(expandableListView);
                            if (!TextUtils.isEmpty(viewId)) {
                                jSONObject.put(AopConstants.ELEMENT_ID, viewId);
                            }
                            jSONObject.put(AopConstants.ELEMENT_TYPE, "ExpandableListView");
                            String str = null;
                            if (view instanceof ViewGroup) {
                                try {
                                    str = AopUtil.traverseView(new StringBuilder(), (ViewGroup) view);
                                    if (!TextUtils.isEmpty(str)) {
                                        str = str.substring(0, str.length() - 1);
                                    }
                                } catch (Exception e) {
                                    SALog.printStackTrace(e);
                                }
                            } else {
                                str = AopUtil.getViewText(view);
                            }
                            if (!TextUtils.isEmpty(str)) {
                                jSONObject.put(AopConstants.ELEMENT_CONTENT, str);
                            }
                            if (fragmentFromView != null) {
                                AopUtil.getScreenNameAndTitleFromFragment(jSONObject, fragmentFromView, activityFromContext);
                            }
                            JSONObject jSONObject2 = (JSONObject) view.getTag(C11574R.C11575id.sensors_analytics_tag_view_properties);
                            if (jSONObject2 != null) {
                                AopUtil.mergeJSONObject(jSONObject2, jSONObject);
                            }
                            SensorsDataAPI.sharedInstance().track(AopConstants.APP_CLICK_EVENT_NAME, jSONObject);
                        }
                    }
                }
            } catch (Exception e2) {
                SALog.printStackTrace(e2);
            }
        }
    }

    public static void trackTabHost(String str) {
        try {
            if (SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) && !AopUtil.isViewIgnored(TabHost.class)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AopConstants.ELEMENT_CONTENT, str);
                jSONObject.put(AopConstants.ELEMENT_TYPE, "TabHost");
                SensorsDataAPI.sharedInstance().track(AopConstants.APP_CLICK_EVENT_NAME, jSONObject);
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c3 A[Catch: Exception -> 0x01e7, TryCatch #11 {Exception -> 0x01e7, blocks: (B:4:0x0003, B:7:0x000e, B:19:0x0033, B:23:0x003c, B:26:0x0043, B:29:0x004a, B:31:0x0050, B:48:0x0095, B:52:0x009c, B:56:0x00ad, B:59:0x00bc, B:61:0x00c3, B:63:0x00cd, B:71:0x00ea, B:75:0x00f8, B:77:0x0100, B:128:0x01d3, B:129:0x01d6, B:79:0x0105, B:81:0x010f, B:84:0x0119, B:96:0x0153, B:98:0x0158, B:99:0x0161, B:102:0x016a, B:104:0x016f, B:106:0x0174, B:107:0x017d, B:110:0x0186, B:112:0x018b, B:114:0x0190, B:117:0x0196, B:119:0x019c, B:120:0x01a3, B:121:0x01a9, B:123:0x01b5, B:125:0x01bb, B:127:0x01cd, B:86:0x0124, B:88:0x012d, B:90:0x013a, B:91:0x0144, B:92:0x0148, B:94:0x014e), top: B:155:0x0003, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void trackTabLayoutSelected(java.lang.Object r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper.trackTabLayoutSelected(java.lang.Object, java.lang.Object):void");
    }

    public static void trackMenuItem(MenuItem menuItem) {
        trackMenuItem(null, menuItem);
    }

    public static void trackMenuItem(Object obj, MenuItem menuItem) {
        View clickView;
        if (menuItem != null) {
            try {
                if (SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) && !AopUtil.isViewIgnored(MenuItem.class) && !isDeBounceTrack(menuItem)) {
                    String str = null;
                    Context context = (obj == null || !(obj instanceof Context)) ? null : (Context) obj;
                    Activity activityFromContext = context != null ? AopUtil.getActivityFromContext(context, null) : null;
                    if (activityFromContext == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) {
                        if (context != null) {
                            try {
                                str = context.getResources().getResourceEntryName(menuItem.getItemId());
                            } catch (Exception e) {
                                SALog.printStackTrace(e);
                            }
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (activityFromContext != null) {
                            SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activityFromContext), jSONObject);
                        }
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject.put(AopConstants.ELEMENT_ID, str);
                        }
                        if (!TextUtils.isEmpty(menuItem.getTitle())) {
                            jSONObject.put(AopConstants.ELEMENT_CONTENT, menuItem.getTitle());
                        }
                        if (Build.VERSION.SDK_INT >= 14 && (clickView = WindowHelper.getClickView(menuItem)) != null) {
                            AopUtil.addViewPathProperties(activityFromContext, clickView, jSONObject);
                        }
                        jSONObject.put(AopConstants.ELEMENT_TYPE, "MenuItem");
                        SensorsDataAPI.sharedInstance().track(AopConstants.APP_CLICK_EVENT_NAME, jSONObject);
                    }
                }
            } catch (Exception e2) {
                SALog.printStackTrace(e2);
            }
        }
    }

    public static void trackRadioGroup(RadioGroup radioGroup, int i) {
        Context context;
        if (radioGroup != null) {
            try {
                if (radioGroup.findViewById(i).isPressed() && SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) && (context = radioGroup.getContext()) != null) {
                    Activity activityFromContext = AopUtil.getActivityFromContext(context, radioGroup);
                    if (activityFromContext == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) {
                        Object fragmentFromView = AopUtil.getFragmentFromView(radioGroup);
                        if ((fragmentFromView == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) && !AopUtil.isViewIgnored(radioGroup)) {
                            JSONObject jSONObject = new JSONObject();
                            String viewId = AopUtil.getViewId(radioGroup);
                            if (!TextUtils.isEmpty(viewId)) {
                                jSONObject.put(AopConstants.ELEMENT_ID, viewId);
                            }
                            if (activityFromContext != null) {
                                SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activityFromContext), jSONObject);
                            }
                            View findViewById = radioGroup.findViewById(i);
                            String str = "RadioButton";
                            if (findViewById != null) {
                                str = AopUtil.getViewType(findViewById.getClass().getCanonicalName(), str);
                            }
                            jSONObject.put(AopConstants.ELEMENT_TYPE, str);
                            int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                            if (activityFromContext != null) {
                                try {
                                    RadioButton radioButton = (RadioButton) activityFromContext.findViewById(checkedRadioButtonId);
                                    if (radioButton != null) {
                                        if (!TextUtils.isEmpty(radioButton.getText())) {
                                            String charSequence = radioButton.getText().toString();
                                            if (!TextUtils.isEmpty(charSequence)) {
                                                jSONObject.put(AopConstants.ELEMENT_CONTENT, charSequence);
                                            }
                                        }
                                        AopUtil.addViewPathProperties(activityFromContext, radioButton, jSONObject);
                                    }
                                } catch (Exception e) {
                                    SALog.printStackTrace(e);
                                }
                            }
                            if (fragmentFromView != null) {
                                AopUtil.getScreenNameAndTitleFromFragment(jSONObject, fragmentFromView, activityFromContext);
                            }
                            JSONObject jSONObject2 = (JSONObject) radioGroup.getTag(C11574R.C11575id.sensors_analytics_tag_view_properties);
                            if (jSONObject2 != null) {
                                AopUtil.mergeJSONObject(jSONObject2, jSONObject);
                            }
                            SensorsDataAPI.sharedInstance().track(AopConstants.APP_CLICK_EVENT_NAME, jSONObject);
                        }
                    }
                }
            } catch (Exception e2) {
                SALog.printStackTrace(e2);
            }
        }
    }

    public static void trackDialog(DialogInterface dialogInterface, int i) {
        Class<?> cls;
        Class<?> cls2;
        ListView listView;
        try {
            if (SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
                Button button = null;
                Dialog dialog = dialogInterface instanceof Dialog ? (Dialog) dialogInterface : null;
                if (dialog != null && !isDeBounceTrack(dialog)) {
                    Activity activityFromContext = AopUtil.getActivityFromContext(dialog.getContext(), null);
                    if (activityFromContext == null) {
                        activityFromContext = dialog.getOwnerActivity();
                    }
                    if ((activityFromContext == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) && !AopUtil.isViewIgnored(Dialog.class)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            if (dialog.getWindow() != null) {
                                String str = (String) dialog.getWindow().getDecorView().getTag(C11574R.C11575id.sensors_analytics_tag_view_id);
                                if (!TextUtils.isEmpty(str)) {
                                    jSONObject.put(AopConstants.ELEMENT_ID, str);
                                }
                            }
                        } catch (Exception e) {
                            SALog.printStackTrace(e);
                        }
                        if (activityFromContext != null) {
                            SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activityFromContext), jSONObject);
                        }
                        jSONObject.put(AopConstants.ELEMENT_TYPE, "Dialog");
                        try {
                            cls = Class.forName("android.support.v7.app.AlertDialog");
                        } catch (Exception unused) {
                            cls = null;
                        }
                        try {
                            cls2 = Class.forName("androidx.appcompat.app.AlertDialog");
                        } catch (Exception unused2) {
                            cls2 = null;
                        }
                        if (cls != null || cls2 != null) {
                            if (cls == null) {
                                cls = cls2;
                            }
                            if (dialog instanceof AlertDialog) {
                                AlertDialog alertDialog = (AlertDialog) dialog;
                                Button button2 = alertDialog.getButton(i);
                                if (button2 != null) {
                                    if (!TextUtils.isEmpty(button2.getText())) {
                                        jSONObject.put(AopConstants.ELEMENT_CONTENT, button2.getText());
                                    }
                                    AopUtil.addViewPathProperties(activityFromContext, button2, jSONObject);
                                } else {
                                    ListView listView2 = alertDialog.getListView();
                                    if (listView2 != null) {
                                        Object item = listView2.getAdapter().getItem(i);
                                        if (item != null && (item instanceof String)) {
                                            jSONObject.put(AopConstants.ELEMENT_CONTENT, item);
                                        }
                                        View childAt = listView2.getChildAt(i);
                                        if (childAt != null) {
                                            AopUtil.addViewPathProperties(activityFromContext, childAt, jSONObject);
                                        }
                                    }
                                }
                            } else if (cls.isInstance(dialog)) {
                                try {
                                    Method method = dialog.getClass().getMethod("getButton", Integer.TYPE);
                                    if (method != null) {
                                        button = (Button) method.invoke(dialog, Integer.valueOf(i));
                                    }
                                } catch (Exception unused3) {
                                }
                                if (button != null) {
                                    if (!TextUtils.isEmpty(button.getText())) {
                                        jSONObject.put(AopConstants.ELEMENT_CONTENT, button.getText());
                                    }
                                    AopUtil.addViewPathProperties(activityFromContext, button, jSONObject);
                                } else {
                                    try {
                                        Method method2 = dialog.getClass().getMethod("getListView", new Class[0]);
                                        if (!(method2 == null || (listView = (ListView) method2.invoke(dialog, new Object[0])) == null)) {
                                            Object item2 = listView.getAdapter().getItem(i);
                                            if (item2 != null && (item2 instanceof String)) {
                                                jSONObject.put(AopConstants.ELEMENT_CONTENT, item2);
                                            }
                                            View childAt2 = listView.getChildAt(i);
                                            if (childAt2 != null) {
                                                AopUtil.addViewPathProperties(activityFromContext, childAt2, jSONObject);
                                            }
                                        }
                                    } catch (Exception unused4) {
                                    }
                                }
                            }
                            SensorsDataAPI.sharedInstance().track(AopConstants.APP_CLICK_EVENT_NAME, jSONObject);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            SALog.printStackTrace(e2);
        }
    }

    public static void trackListView(AdapterView<?> adapterView, View view, int i) {
        Context context;
        if (view != null) {
            try {
                if (SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) && (context = view.getContext()) != null) {
                    Activity activityFromContext = AopUtil.getActivityFromContext(context, view);
                    if (activityFromContext == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) {
                        Object fragmentFromView = AopUtil.getFragmentFromView(adapterView);
                        if ((fragmentFromView == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) && !AopUtil.isViewIgnored(adapterView)) {
                            JSONObject jSONObject = new JSONObject();
                            if (adapterView instanceof ListView) {
                                jSONObject.put(AopConstants.ELEMENT_TYPE, "ListView");
                                if (AopUtil.isViewIgnored(ListView.class)) {
                                    return;
                                }
                            } else if (adapterView instanceof GridView) {
                                jSONObject.put(AopConstants.ELEMENT_TYPE, "GridView");
                                if (AopUtil.isViewIgnored(GridView.class)) {
                                    return;
                                }
                            } else if (adapterView instanceof Spinner) {
                                jSONObject.put(AopConstants.ELEMENT_TYPE, "Spinner");
                                if (AopUtil.isViewIgnored(Spinner.class)) {
                                    return;
                                }
                            }
                            String viewId = AopUtil.getViewId(adapterView);
                            if (!TextUtils.isEmpty(viewId)) {
                                jSONObject.put(AopConstants.ELEMENT_ID, viewId);
                            }
                            Object adapter = adapterView.getAdapter();
                            if (adapter instanceof HeaderViewListAdapter) {
                                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                            }
                            if (adapter instanceof SensorsAdapterViewItemTrackProperties) {
                                try {
                                    JSONObject sensorsItemTrackProperties = ((SensorsAdapterViewItemTrackProperties) adapter).getSensorsItemTrackProperties(i);
                                    if (sensorsItemTrackProperties != null) {
                                        AopUtil.mergeJSONObject(sensorsItemTrackProperties, jSONObject);
                                    }
                                } catch (JSONException e) {
                                    SALog.printStackTrace(e);
                                }
                            }
                            AopUtil.addViewPathProperties(activityFromContext, view, jSONObject);
                            if (activityFromContext != null) {
                                SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activityFromContext), jSONObject);
                            }
                            String str = null;
                            if (view instanceof ViewGroup) {
                                try {
                                    str = AopUtil.traverseView(new StringBuilder(), (ViewGroup) view);
                                    if (!TextUtils.isEmpty(str)) {
                                        str = str.substring(0, str.length() - 1);
                                    }
                                } catch (Exception e2) {
                                    SALog.printStackTrace(e2);
                                }
                            } else {
                                str = AopUtil.getViewText(view);
                            }
                            if (!TextUtils.isEmpty(str)) {
                                jSONObject.put(AopConstants.ELEMENT_CONTENT, str);
                            }
                            if (fragmentFromView != null) {
                                AopUtil.getScreenNameAndTitleFromFragment(jSONObject, fragmentFromView, activityFromContext);
                            }
                            JSONObject jSONObject2 = (JSONObject) view.getTag(C11574R.C11575id.sensors_analytics_tag_view_properties);
                            if (jSONObject2 != null) {
                                AopUtil.mergeJSONObject(jSONObject2, jSONObject);
                            }
                            SensorsDataAPI.sharedInstance().track(AopConstants.APP_CLICK_EVENT_NAME, jSONObject);
                        }
                    }
                }
            } catch (Exception e3) {
                SALog.printStackTrace(e3);
            }
        }
    }

    public static void trackDrawerOpened(View view) {
        if (view != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AopConstants.ELEMENT_CONTENT, "Open");
                SensorsDataAPI.sharedInstance().setViewProperties(view, jSONObject);
                trackViewOnClick(view);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public static void trackDrawerClosed(View view) {
        if (view != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AopConstants.ELEMENT_CONTENT, "Close");
                SensorsDataAPI.sharedInstance().setViewProperties(view, jSONObject);
                trackViewOnClick(view);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public static void trackViewOnClick(View view) {
        if (view != null) {
            trackViewOnClick(view, view.isPressed());
        }
    }

    public static void trackViewOnClick(View view, boolean z) {
        if (view != null) {
            try {
                if (SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
                    Activity activityFromContext = AopUtil.getActivityFromContext(view.getContext(), view);
                    if (activityFromContext == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) {
                        Object fragmentFromView = AopUtil.getFragmentFromView(view);
                        if ((fragmentFromView == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) && !AopUtil.isViewIgnored(view) && !SensorsDataUtils.isDoubleClick(view)) {
                            JSONObject jSONObject = new JSONObject();
                            if (AopUtil.injectClickInfo(view, jSONObject, z)) {
                                SensorsDataAPI.sharedInstance().track(AopConstants.APP_CLICK_EVENT_NAME, jSONObject);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public static void track(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = null;
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        jSONObject = new JSONObject(str2);
                    } catch (Exception e) {
                        SALog.printStackTrace(e);
                    }
                }
                SensorsDataAPI.sharedInstance().track(str, jSONObject);
            }
        } catch (Exception e2) {
            SALog.printStackTrace(e2);
        }
    }
}
