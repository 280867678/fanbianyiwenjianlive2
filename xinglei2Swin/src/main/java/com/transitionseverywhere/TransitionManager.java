package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.os.Build.VERSION;
import android.view.View;
import android.view.View.OnAttachStateChangeListener;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnPreDrawListener;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.transitionseverywhere.Transition.TransitionListenerAdapter;
import com.transitionseverywhere.utils.ViewGroupOverlayUtils;
import com.transitionseverywhere.utils.ViewGroupUtils;
import com.transitionseverywhere.utils.ViewUtils;
import java.util.ArrayList;
import java.util.Iterator;

public class TransitionManager {
    private static final String[] EMPTY_STRINGS = new String[0];
    private static String LOG_TAG = "TransitionManager";
    private static Transition sDefaultTransition = new AutoTransition();
    private static ArrayList<ViewGroup> sPendingTransitions = new ArrayList();
    ArrayMap<Scene, ArrayMap<Scene, Transition>> mScenePairTransitions = new ArrayMap();
    ArrayMap<Scene, Transition> mSceneTransitions = new ArrayMap();

    @TargetApi(12)
    private static class MultiListener implements OnPreDrawListener, OnAttachStateChangeListener {
        ViewGroup mSceneRoot;
        Transition mTransition;

        public void onViewAttachedToWindow(View view) {
        }

        MultiListener(Transition transition, ViewGroup viewGroup) {
            this.mTransition = transition;
            this.mSceneRoot = viewGroup;
        }

        private void removeListeners() {
            this.mSceneRoot.getViewTreeObserver().removeOnPreDrawListener(this);
            this.mSceneRoot.removeOnAttachStateChangeListener(this);
        }

        public void onViewDetachedFromWindow(View view) {
            removeListeners();
            TransitionManager.sPendingTransitions.remove(this.mSceneRoot);
            view = TransitionManager.getRunningTransitions(this.mSceneRoot);
            if (view.size() > 0) {
                view = view.iterator();
                while (view.hasNext()) {
                    ((Transition) view.next()).resume(this.mSceneRoot);
                }
            }
            this.mTransition.clearValues(true);
        }

        public boolean onPreDraw() {
            removeListeners();
            if (!TransitionManager.sPendingTransitions.remove(this.mSceneRoot)) {
                return true;
            }
            Object access$100 = TransitionManager.getRunningTransitions(this.mSceneRoot);
            ArrayList arrayList = null;
            if (access$100.size() > 0) {
                arrayList = new ArrayList(access$100);
            }
            access$100.add(this.mTransition);
            this.mTransition.addListener(new TransitionListenerAdapter() {
                public void onTransitionEnd(Transition transition) {
                    TransitionManager.getRunningTransitions(MultiListener.this.mSceneRoot).remove(transition);
                }
            });
            boolean access$200 = TransitionManager.cancelAllSystemLayoutTransitions(this.mSceneRoot);
            this.mTransition.captureValues(this.mSceneRoot, false);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).resume(this.mSceneRoot);
                }
            }
            this.mTransition.playTransition(this.mSceneRoot);
            return access$200 ^ true;
        }
    }

    public void setDefaultTransition(Transition transition) {
        sDefaultTransition = transition;
    }

    public static Transition getDefaultTransition() {
        return sDefaultTransition;
    }

    public void setTransition(Scene scene, Transition transition) {
        this.mSceneTransitions.put(scene, transition);
    }

    public void setTransition(Scene scene, Scene scene2, Transition transition) {
        SimpleArrayMap simpleArrayMap = (ArrayMap) this.mScenePairTransitions.get(scene2);
        if (simpleArrayMap == null) {
            simpleArrayMap = new ArrayMap();
            this.mScenePairTransitions.put(scene2, simpleArrayMap);
        }
        simpleArrayMap.put(scene, transition);
    }

    private Transition getTransition(Scene scene) {
        View sceneRoot = scene.getSceneRoot();
        if (sceneRoot != null) {
            Scene currentScene = Scene.getCurrentScene(sceneRoot);
            if (currentScene != null) {
                ArrayMap arrayMap = (ArrayMap) this.mScenePairTransitions.get(scene);
                if (arrayMap != null) {
                    Transition transition = (Transition) arrayMap.get(currentScene);
                    if (transition != null) {
                        return transition;
                    }
                }
            }
        }
        scene = (Transition) this.mSceneTransitions.get(scene);
        if (scene == null) {
            scene = sDefaultTransition;
        }
        return scene;
    }

    private static void changeScene(Scene scene, Transition transition) {
        View sceneRoot = scene.getSceneRoot();
        if (!sPendingTransitions.contains(sceneRoot)) {
            Transition transition2 = null;
            if (isTransitionsAllowed()) {
                sPendingTransitions.add(sceneRoot);
                if (transition != null) {
                    transition2 = transition.clone();
                    transition2.setSceneRoot(sceneRoot);
                }
                transition = Scene.getCurrentScene(sceneRoot);
                if (!(transition == null || transition2 == null || transition.isCreatedFromLayoutResource() == null)) {
                    transition2.setCanRemoveViews(true);
                }
            }
            sceneChangeSetup(sceneRoot, transition2);
            scene.enter();
            sceneChangeRunTransition(sceneRoot, transition2);
        }
    }

    private static ArrayList<Transition> getRunningTransitions(ViewGroup viewGroup) {
        ArrayList<Transition> arrayList = (ArrayList) viewGroup.getTag(R.id.runningTransitions);
        if (arrayList != null) {
            return arrayList;
        }
        arrayList = new ArrayList();
        viewGroup.setTag(R.id.runningTransitions, arrayList);
        return arrayList;
    }

    @TargetApi(12)
    private static void sceneChangeRunTransition(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null || !isTransitionsAllowed()) {
            sPendingTransitions.remove(viewGroup);
            return;
        }
        ViewGroupOverlayUtils.initializeOverlay(viewGroup);
        Object multiListener = new MultiListener(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(multiListener);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(multiListener);
    }

    private static boolean cancelAllSystemLayoutTransitions(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean cancelLayoutTransition = ViewGroupUtils.cancelLayoutTransition(viewGroup);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (!cancelAllSystemLayoutTransitions(viewGroup.getChildAt(i))) {
                if (!cancelLayoutTransition) {
                    cancelLayoutTransition = false;
                }
            }
            cancelLayoutTransition = true;
        }
        return cancelLayoutTransition;
    }

    private static void sceneChangeSetup(ViewGroup viewGroup, Transition transition) {
        if (isTransitionsAllowed()) {
            ArrayList runningTransitions = getRunningTransitions(viewGroup);
            if (runningTransitions.size() > 0) {
                Iterator it = runningTransitions.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).pause(viewGroup);
                }
            }
            if (transition != null) {
                transition.captureValues(viewGroup, true);
            }
        }
        viewGroup = Scene.getCurrentScene(viewGroup);
        if (viewGroup != null) {
            viewGroup.exit();
        }
    }

    public void transitionTo(Scene scene) {
        changeScene(scene, getTransition(scene));
    }

    public static void go(Scene scene) {
        changeScene(scene, sDefaultTransition);
    }

    public static void go(Scene scene, Transition transition) {
        changeScene(scene, transition);
    }

    public static void beginDelayedTransition(ViewGroup viewGroup) {
        beginDelayedTransition(viewGroup, null);
    }

    public static void beginDelayedTransition(ViewGroup viewGroup, Transition transition) {
        if (!sPendingTransitions.contains(viewGroup) && ViewUtils.isLaidOut(viewGroup, true)) {
            sPendingTransitions.add(viewGroup);
            if (transition == null) {
                transition = sDefaultTransition;
            }
            transition = transition.clone();
            sceneChangeSetup(viewGroup, transition);
            Scene.setCurrentScene(viewGroup, null);
            sceneChangeRunTransition(viewGroup, transition);
        }
    }

    public static void endTransitions(ViewGroup viewGroup) {
        sPendingTransitions.remove(viewGroup);
        viewGroup = getRunningTransitions(viewGroup);
        if (viewGroup != null && !viewGroup.isEmpty()) {
            ArrayList arrayList = new ArrayList(viewGroup);
            for (viewGroup = arrayList.size() - 1; viewGroup >= null; viewGroup--) {
                ((Transition) arrayList.get(viewGroup)).end();
            }
        }
    }

    public static boolean isTransitionsAllowed() {
        return VERSION.SDK_INT >= 14;
    }

    public static void setTransitionName(View view, String str) {
        ViewUtils.setTransitionName(view, str);
    }

    public static String getTransitionName(View view) {
        return ViewUtils.getTransitionName(view);
    }
}
