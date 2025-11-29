package timber.log;

import android.os.Build;
import android.util.Log;
import com.seven.movie.common.utils.IOUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes14.dex */
public final class Timber {
    private static final Tree[] TREE_ARRAY_EMPTY = new Tree[0];
    private static final List<Tree> FOREST = new ArrayList();
    static volatile Tree[] forestAsArray = TREE_ARRAY_EMPTY;
    private static final Tree TREE_OF_SOULS = new Tree() { // from class: timber.log.Timber.1
        @Override // timber.log.Timber.Tree
        /* renamed from: v */
        public void mo15v(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo15v(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: v */
        public void mo13v(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo13v(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: v */
        public void mo14v(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo14v(th);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: d */
        public void mo24d(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo24d(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: d */
        public void mo22d(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo22d(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: d */
        public void mo23d(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo23d(th);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: i */
        public void mo18i(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo18i(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: i */
        public void mo16i(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo16i(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: i */
        public void mo17i(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo17i(th);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: w */
        public void mo12w(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo12w(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: w */
        public void mo10w(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo10w(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: w */
        public void mo11w(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo11w(th);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: e */
        public void mo21e(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo21e(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: e */
        public void mo19e(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo19e(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: e */
        public void mo20e(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo20e(th);
            }
        }

        @Override // timber.log.Timber.Tree
        public void wtf(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.wtf(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        public void wtf(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.wtf(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        public void wtf(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.wtf(th);
            }
        }

        @Override // timber.log.Timber.Tree
        public void log(int i, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.log(i, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        public void log(int i, Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.log(i, th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        public void log(int i, Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.log(i, th);
            }
        }

        @Override // timber.log.Timber.Tree
        protected void log(int i, String str, @NotNull String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }
    };

    /* renamed from: v */
    public static void m30v(@NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo15v(str, objArr);
    }

    /* renamed from: v */
    public static void m28v(Throwable th, @NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo13v(th, str, objArr);
    }

    /* renamed from: v */
    public static void m29v(Throwable th) {
        TREE_OF_SOULS.mo14v(th);
    }

    /* renamed from: d */
    public static void m39d(@NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo24d(str, objArr);
    }

    /* renamed from: d */
    public static void m37d(Throwable th, @NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo22d(th, str, objArr);
    }

    /* renamed from: d */
    public static void m38d(Throwable th) {
        TREE_OF_SOULS.mo23d(th);
    }

    /* renamed from: i */
    public static void m33i(@NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo18i(str, objArr);
    }

    /* renamed from: i */
    public static void m31i(Throwable th, @NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo16i(th, str, objArr);
    }

    /* renamed from: i */
    public static void m32i(Throwable th) {
        TREE_OF_SOULS.mo17i(th);
    }

    /* renamed from: w */
    public static void m27w(@NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo12w(str, objArr);
    }

    /* renamed from: w */
    public static void m25w(Throwable th, @NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo10w(th, str, objArr);
    }

    /* renamed from: w */
    public static void m26w(Throwable th) {
        TREE_OF_SOULS.mo11w(th);
    }

    /* renamed from: e */
    public static void m36e(@NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo21e(str, objArr);
    }

    /* renamed from: e */
    public static void m34e(Throwable th, @NonNls String str, Object... objArr) {
        TREE_OF_SOULS.mo19e(th, str, objArr);
    }

    /* renamed from: e */
    public static void m35e(Throwable th) {
        TREE_OF_SOULS.mo20e(th);
    }

    public static void wtf(@NonNls String str, Object... objArr) {
        TREE_OF_SOULS.wtf(str, objArr);
    }

    public static void wtf(Throwable th, @NonNls String str, Object... objArr) {
        TREE_OF_SOULS.wtf(th, str, objArr);
    }

    public static void wtf(Throwable th) {
        TREE_OF_SOULS.wtf(th);
    }

    public static void log(int i, @NonNls String str, Object... objArr) {
        TREE_OF_SOULS.log(i, str, objArr);
    }

    public static void log(int i, Throwable th, @NonNls String str, Object... objArr) {
        TREE_OF_SOULS.log(i, th, str, objArr);
    }

    public static void log(int i, Throwable th) {
        TREE_OF_SOULS.log(i, th);
    }

    @NotNull
    public static Tree asTree() {
        return TREE_OF_SOULS;
    }

    @NotNull
    public static Tree tag(String str) {
        for (Tree tree : forestAsArray) {
            tree.explicitTag.set(str);
        }
        return TREE_OF_SOULS;
    }

    public static void plant(@NotNull Tree tree) {
        if (tree == null) {
            throw new NullPointerException("tree == null");
        } else if (tree != TREE_OF_SOULS) {
            synchronized (FOREST) {
                FOREST.add(tree);
                forestAsArray = (Tree[]) FOREST.toArray(new Tree[FOREST.size()]);
            }
        } else {
            throw new IllegalArgumentException("Cannot plant Timber into itself.");
        }
    }

    public static void plant(@NotNull Tree... treeArr) {
        if (treeArr != null) {
            for (Tree tree : treeArr) {
                if (tree == null) {
                    throw new NullPointerException("trees contains null");
                } else if (tree == TREE_OF_SOULS) {
                    throw new IllegalArgumentException("Cannot plant Timber into itself.");
                }
            }
            synchronized (FOREST) {
                Collections.addAll(FOREST, treeArr);
                forestAsArray = (Tree[]) FOREST.toArray(new Tree[FOREST.size()]);
            }
            return;
        }
        throw new NullPointerException("trees == null");
    }

    public static void uproot(@NotNull Tree tree) {
        synchronized (FOREST) {
            if (FOREST.remove(tree)) {
                forestAsArray = (Tree[]) FOREST.toArray(new Tree[FOREST.size()]);
            } else {
                throw new IllegalArgumentException("Cannot uproot tree which is not planted: " + tree);
            }
        }
    }

    public static void uprootAll() {
        synchronized (FOREST) {
            FOREST.clear();
            forestAsArray = TREE_ARRAY_EMPTY;
        }
    }

    @NotNull
    public static List<Tree> forest() {
        List<Tree> unmodifiableList;
        synchronized (FOREST) {
            unmodifiableList = Collections.unmodifiableList(new ArrayList(FOREST));
        }
        return unmodifiableList;
    }

    public static int treeCount() {
        int size;
        synchronized (FOREST) {
            size = FOREST.size();
        }
        return size;
    }

    private Timber() {
        throw new AssertionError("No instances.");
    }

    /* loaded from: classes14.dex */
    public static abstract class Tree {
        final ThreadLocal<String> explicitTag = new ThreadLocal<>();

        @Deprecated
        protected boolean isLoggable(int i) {
            return true;
        }

        protected abstract void log(int i, @Nullable String str, @NotNull String str2, @Nullable Throwable th);

        @Nullable
        String getTag() {
            String str = this.explicitTag.get();
            if (str != null) {
                this.explicitTag.remove();
            }
            return str;
        }

        /* renamed from: v */
        public void mo15v(String str, Object... objArr) {
            prepareLog(2, null, str, objArr);
        }

        /* renamed from: v */
        public void mo13v(Throwable th, String str, Object... objArr) {
            prepareLog(2, th, str, objArr);
        }

        /* renamed from: v */
        public void mo14v(Throwable th) {
            prepareLog(2, th, null, new Object[0]);
        }

        /* renamed from: d */
        public void mo24d(String str, Object... objArr) {
            prepareLog(3, null, str, objArr);
        }

        /* renamed from: d */
        public void mo22d(Throwable th, String str, Object... objArr) {
            prepareLog(3, th, str, objArr);
        }

        /* renamed from: d */
        public void mo23d(Throwable th) {
            prepareLog(3, th, null, new Object[0]);
        }

        /* renamed from: i */
        public void mo18i(String str, Object... objArr) {
            prepareLog(4, null, str, objArr);
        }

        /* renamed from: i */
        public void mo16i(Throwable th, String str, Object... objArr) {
            prepareLog(4, th, str, objArr);
        }

        /* renamed from: i */
        public void mo17i(Throwable th) {
            prepareLog(4, th, null, new Object[0]);
        }

        /* renamed from: w */
        public void mo12w(String str, Object... objArr) {
            prepareLog(5, null, str, objArr);
        }

        /* renamed from: w */
        public void mo10w(Throwable th, String str, Object... objArr) {
            prepareLog(5, th, str, objArr);
        }

        /* renamed from: w */
        public void mo11w(Throwable th) {
            prepareLog(5, th, null, new Object[0]);
        }

        /* renamed from: e */
        public void mo21e(String str, Object... objArr) {
            prepareLog(6, null, str, objArr);
        }

        /* renamed from: e */
        public void mo19e(Throwable th, String str, Object... objArr) {
            prepareLog(6, th, str, objArr);
        }

        /* renamed from: e */
        public void mo20e(Throwable th) {
            prepareLog(6, th, null, new Object[0]);
        }

        public void wtf(String str, Object... objArr) {
            prepareLog(7, null, str, objArr);
        }

        public void wtf(Throwable th, String str, Object... objArr) {
            prepareLog(7, th, str, objArr);
        }

        public void wtf(Throwable th) {
            prepareLog(7, th, null, new Object[0]);
        }

        public void log(int i, String str, Object... objArr) {
            prepareLog(i, null, str, objArr);
        }

        public void log(int i, Throwable th, String str, Object... objArr) {
            prepareLog(i, th, str, objArr);
        }

        public void log(int i, Throwable th) {
            prepareLog(i, th, null, new Object[0]);
        }

        protected boolean isLoggable(@Nullable String str, int i) {
            return isLoggable(i);
        }

        private void prepareLog(int i, Throwable th, String str, Object... objArr) {
            String tag = getTag();
            if (isLoggable(tag, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = formatMessage(str, objArr);
                    }
                    if (th != null) {
                        str = str + IOUtils.LINE_SEPARATOR_UNIX + getStackTraceString(th);
                    }
                } else if (th != null) {
                    str = getStackTraceString(th);
                } else {
                    return;
                }
                log(i, tag, str, th);
            }
        }

        protected String formatMessage(@NotNull String str, @NotNull Object[] objArr) {
            return String.format(str, objArr);
        }

        private String getStackTraceString(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }
    }

    /* loaded from: classes14.dex */
    public static class DebugTree extends Tree {
        private static final Pattern ANONYMOUS_CLASS = Pattern.compile("(\\$\\d+)+$");
        private static final int CALL_STACK_INDEX = 5;
        private static final int MAX_LOG_LENGTH = 4000;
        private static final int MAX_TAG_LENGTH = 23;

        @Nullable
        protected String createStackElementTag(@NotNull StackTraceElement stackTraceElement) {
            String className = stackTraceElement.getClassName();
            Matcher matcher = ANONYMOUS_CLASS.matcher(className);
            if (matcher.find()) {
                className = matcher.replaceAll("");
            }
            String substring = className.substring(className.lastIndexOf(46) + 1);
            return (substring.length() <= 23 || Build.VERSION.SDK_INT >= 24) ? substring : substring.substring(0, 23);
        }

        @Override // timber.log.Timber.Tree
        final String getTag() {
            String tag = super.getTag();
            if (tag != null) {
                return tag;
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length > 5) {
                return createStackElementTag(stackTrace[5]);
            }
            throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // timber.log.Timber.Tree
        public void log(int i, String str, @NotNull String str2, Throwable th) {
            int min;
            if (str2.length() >= 4000) {
                int i2 = 0;
                int length = str2.length();
                while (i2 < length) {
                    int indexOf = str2.indexOf(10, i2);
                    if (indexOf == -1) {
                        indexOf = length;
                    }
                    while (true) {
                        min = Math.min(indexOf, i2 + 4000);
                        String substring = str2.substring(i2, min);
                        if (i == 7) {
                            Log.wtf(str, substring);
                        } else {
                            Log.println(i, str, substring);
                        }
                        if (min >= indexOf) {
                            break;
                        }
                        i2 = min;
                    }
                    i2 = min + 1;
                }
            } else if (i == 7) {
                Log.wtf(str, str2);
            } else {
                Log.println(i, str, str2);
            }
        }
    }
}
