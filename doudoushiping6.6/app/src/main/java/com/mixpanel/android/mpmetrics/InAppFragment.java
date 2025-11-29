package com.mixpanel.android.mpmetrics;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.mixpanel.android.C8279R;
import com.mixpanel.android.mpmetrics.UpdateDisplayState;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.util.C8440k;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"ClickableViewAccessibility"})
@TargetApi(16)
/* loaded from: classes3.dex */
public class InAppFragment extends Fragment {

    /* renamed from: k */
    private static final String f26731k = "MixpanelAPI.InAppFrag";

    /* renamed from: l */
    private static final int f26732l = 10000;

    /* renamed from: a */
    private C8369j f26733a;

    /* renamed from: b */
    private Activity f26734b;

    /* renamed from: c */
    private GestureDetector f26735c;

    /* renamed from: d */
    private Handler f26736d;

    /* renamed from: e */
    private int f26737e;

    /* renamed from: f */
    private UpdateDisplayState.DisplayState.InAppNotificationState f26738f;

    /* renamed from: g */
    private Runnable f26739g;

    /* renamed from: h */
    private Runnable f26740h;

    /* renamed from: i */
    private View f26741i;

    /* renamed from: j */
    private AtomicBoolean f26742j = new AtomicBoolean();

    /* renamed from: a */
    public void m43052a(C8369j jVar, int i, UpdateDisplayState.DisplayState.InAppNotificationState inAppNotificationState) {
        this.f26733a = jVar;
        this.f26737e = i;
        this.f26738f = inAppNotificationState;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f26734b = activity;
        if (this.f26738f == null) {
            m43054a();
            return;
        }
        this.f26736d = new Handler();
        this.f26739g = new Runnable() { // from class: com.mixpanel.android.mpmetrics.InAppFragment.1
            @Override // java.lang.Runnable
            public void run() {
                InAppFragment.this.m43051b();
            }
        };
        this.f26740h = new Runnable() { // from class: com.mixpanel.android.mpmetrics.InAppFragment.2
            @Override // java.lang.Runnable
            public void run() {
                InAppFragment.this.f26741i.setVisibility(0);
                InAppFragment.this.f26741i.setOnTouchListener(new View.OnTouchListener() { // from class: com.mixpanel.android.mpmetrics.InAppFragment.2.1
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        return InAppFragment.this.f26735c.onTouchEvent(motionEvent);
                    }
                });
                float applyDimension = TypedValue.applyDimension(1, 65.0f, InAppFragment.this.f26734b.getResources().getDisplayMetrics());
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, applyDimension, 0.0f);
                translateAnimation.setInterpolator(new DecelerateInterpolator());
                translateAnimation.setDuration(200L);
                InAppFragment.this.f26741i.startAnimation(translateAnimation);
                float f = applyDimension / 2.0f;
                ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, f, f);
                scaleAnimation.setInterpolator(new animationInterpolatorC8324a());
                scaleAnimation.setDuration(400L);
                scaleAnimation.setStartOffset(200L);
                ((ImageView) InAppFragment.this.f26741i.findViewById(C8279R.C8282id.com_mixpanel_android_notification_image)).startAnimation(scaleAnimation);
            }
        };
        this.f26735c = new GestureDetector(activity, new GestureDetector.OnGestureListener() { // from class: com.mixpanel.android.mpmetrics.InAppFragment.3
            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (f2 <= 0.0f) {
                    return true;
                }
                InAppFragment.this.m43051b();
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                MiniInAppNotification miniInAppNotification = (MiniInAppNotification) InAppFragment.this.f26738f.m42886c();
                String p = miniInAppNotification.m43000p();
                JSONObject jSONObject = null;
                if (p != null && p.length() > 0) {
                    try {
                        Uri parse = Uri.parse(p);
                        try {
                            InAppFragment.this.f26734b.startActivity(new Intent("android.intent.action.VIEW", parse));
                        } catch (ActivityNotFoundException unused) {
                            C8435f.m42389c(InAppFragment.f26731k, "User doesn't have an activity for notification URI " + parse);
                        }
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("url", p);
                                jSONObject = jSONObject2;
                            } catch (JSONException unused2) {
                                jSONObject = jSONObject2;
                                C8435f.m42385e(InAppFragment.f26731k, "Can't put url into json properties");
                                InAppFragment.this.f26733a.m42687g().mo42642a("$campaign_open", miniInAppNotification, jSONObject);
                                InAppFragment.this.m43051b();
                                return true;
                            }
                        } catch (JSONException unused3) {
                        }
                    } catch (IllegalArgumentException e) {
                        C8435f.m42388c(InAppFragment.f26731k, "Can't parse notification URI, will not take any action", e);
                        return true;
                    }
                }
                InAppFragment.this.f26733a.m42687g().mo42642a("$campaign_open", miniInAppNotification, jSONObject);
                InAppFragment.this.m43051b();
                return true;
            }
        });
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f26742j.set(false);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        if (this.f26738f == null) {
            m43054a();
        } else {
            this.f26741i = layoutInflater.inflate(C8279R.C8283layout.com_mixpanel_android_activity_notification_mini, viewGroup, false);
            TextView textView = (TextView) this.f26741i.findViewById(C8279R.C8282id.com_mixpanel_android_notification_title);
            ImageView imageView = (ImageView) this.f26741i.findViewById(C8279R.C8282id.com_mixpanel_android_notification_image);
            MiniInAppNotification miniInAppNotification = (MiniInAppNotification) this.f26738f.m42886c();
            textView.setText(miniInAppNotification.m43036h());
            textView.setTextColor(miniInAppNotification.m43035i());
            imageView.setImageBitmap(miniInAppNotification.m43031m());
            this.f26736d.postDelayed(this.f26739g, 10000L);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(miniInAppNotification.m43038f());
            gradientDrawable.setCornerRadius(C8440k.m42378a(7.0f, getActivity()));
            gradientDrawable.setStroke((int) C8440k.m42378a(2.0f, getActivity()), miniInAppNotification.m42998r());
            if (Build.VERSION.SDK_INT < 16) {
                this.f26741i.setBackgroundDrawable(gradientDrawable);
            } else {
                this.f26741i.setBackground(gradientDrawable);
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), this.f26738f.m42886c().m43031m());
            bitmapDrawable.setColorFilter(miniInAppNotification.m42999q(), PorterDuff.Mode.SRC_ATOP);
            imageView.setImageDrawable(bitmapDrawable);
        }
        return this.f26741i;
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.f26742j.get()) {
            this.f26734b.getFragmentManager().beginTransaction().remove(this).commit();
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        this.f26736d.postDelayed(this.f26740h, 500L);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m43054a();
    }

    /* renamed from: a */
    private void m43054a() {
        if (!this.f26742j.get()) {
            Handler handler = this.f26736d;
            if (handler != null) {
                handler.removeCallbacks(this.f26739g);
                this.f26736d.removeCallbacks(this.f26740h);
            }
            UpdateDisplayState.m42904a(this.f26737e);
            FragmentManager fragmentManager = this.f26734b.getFragmentManager();
            try {
                fragmentManager.beginTransaction().remove(this).commit();
            } catch (IllegalStateException unused) {
                fragmentManager.beginTransaction().remove(this).commitAllowingStateLoss();
            }
        }
        this.f26742j.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m43051b() {
        boolean isDestroyed = Build.VERSION.SDK_INT >= 17 ? this.f26734b.isDestroyed() : false;
        Activity activity = this.f26734b;
        if (activity != null && !activity.isFinishing() && !isDestroyed && !this.f26742j.get()) {
            this.f26736d.removeCallbacks(this.f26739g);
            this.f26736d.removeCallbacks(this.f26740h);
            FragmentManager fragmentManager = this.f26734b.getFragmentManager();
            try {
                fragmentManager.beginTransaction().setCustomAnimations(0, C8279R.animator.com_mixpanel_android_slide_down).remove(this).commit();
            } catch (IllegalStateException unused) {
                fragmentManager.beginTransaction().setCustomAnimations(0, C8279R.animator.com_mixpanel_android_slide_down).remove(this).commitAllowingStateLoss();
            }
            UpdateDisplayState.m42904a(this.f26737e);
            this.f26742j.set(true);
        }
    }

    /* renamed from: com.mixpanel.android.mpmetrics.InAppFragment$a  reason: invalid class name */
    /* loaded from: classes4.dex */
    private class animationInterpolatorC8324a implements Interpolator {
        public animationInterpolatorC8324a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return ((float) (-(Math.pow(2.718281828459045d, (-8.0f) * f) * Math.cos(f * 12.0f)))) + 1.0f;
        }
    }
}
