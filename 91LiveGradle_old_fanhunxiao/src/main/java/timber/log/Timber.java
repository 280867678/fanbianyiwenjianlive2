package timber.log;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

public final class Timber {
    private static final List<Tree> FOREST = new ArrayList();
    private static final Tree[] TREE_ARRAY_EMPTY = new Tree[0];
    private static final Tree TREE_OF_SOULS = new Tree() {
        /* class timber.log.Timber.C52541 */

        @Override // timber.log.Timber.Tree
        /* renamed from: v */
        public void mo60919v(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60919v(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: v */
        public void mo60921v(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60921v(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: v */
        public void mo60920v(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60920v(th);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: d */
        public void mo60907d(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60907d(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: d */
        public void mo60909d(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60909d(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: d */
        public void mo60908d(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60908d(th);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: i */
        public void mo60913i(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60913i(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: i */
        public void mo60915i(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60915i(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: i */
        public void mo60914i(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60914i(th);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: w */
        public void mo60922w(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60922w(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: w */
        public void mo60924w(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60924w(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: w */
        public void mo60923w(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60923w(th);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: e */
        public void mo60910e(String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60910e(str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: e */
        public void mo60912e(Throwable th, String str, Object... objArr) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60912e(th, str, objArr);
            }
        }

        @Override // timber.log.Timber.Tree
        /* renamed from: e */
        public void mo60911e(Throwable th) {
            for (Tree tree : Timber.forestAsArray) {
                tree.mo60911e(th);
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

        /* access modifiers changed from: protected */
        @Override // timber.log.Timber.Tree
        public void log(int i, String str, String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }
    };
    static volatile Tree[] forestAsArray = TREE_ARRAY_EMPTY;

    public static Tree tag(String str) {
        for (Tree tree : forestAsArray) {
            tree.explicitTag.set(str);
        }
        return TREE_OF_SOULS;
    }

    public static void plant(Tree tree) {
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

    public static abstract class Tree {
        final ThreadLocal<String> explicitTag = new ThreadLocal<>();

        /* access modifiers changed from: protected */
        @Deprecated
        public boolean isLoggable(int i) {
            return true;
        }

        /* access modifiers changed from: protected */
        public abstract void log(int i, String str, String str2, Throwable th);

        /* access modifiers changed from: package-private */
        public String getTag() {
            String str = this.explicitTag.get();
            if (str != null) {
                this.explicitTag.remove();
            }
            return str;
        }

        /* renamed from: v */
        public void mo60919v(String str, Object... objArr) {
            prepareLog(2, null, str, objArr);
        }

        /* renamed from: v */
        public void mo60921v(Throwable th, String str, Object... objArr) {
            prepareLog(2, th, str, objArr);
        }

        /* renamed from: v */
        public void mo60920v(Throwable th) {
            prepareLog(2, th, null, new Object[0]);
        }

        /* renamed from: d */
        public void mo60907d(String str, Object... objArr) {
            prepareLog(3, null, str, objArr);
        }

        /* renamed from: d */
        public void mo60909d(Throwable th, String str, Object... objArr) {
            prepareLog(3, th, str, objArr);
        }

        /* renamed from: d */
        public void mo60908d(Throwable th) {
            prepareLog(3, th, null, new Object[0]);
        }

        /* renamed from: i */
        public void mo60913i(String str, Object... objArr) {
            prepareLog(4, null, str, objArr);
        }

        /* renamed from: i */
        public void mo60915i(Throwable th, String str, Object... objArr) {
            prepareLog(4, th, str, objArr);
        }

        /* renamed from: i */
        public void mo60914i(Throwable th) {
            prepareLog(4, th, null, new Object[0]);
        }

        /* renamed from: w */
        public void mo60922w(String str, Object... objArr) {
            prepareLog(5, null, str, objArr);
        }

        /* renamed from: w */
        public void mo60924w(Throwable th, String str, Object... objArr) {
            prepareLog(5, th, str, objArr);
        }

        /* renamed from: w */
        public void mo60923w(Throwable th) {
            prepareLog(5, th, null, new Object[0]);
        }

        /* renamed from: e */
        public void mo60910e(String str, Object... objArr) {
            prepareLog(6, null, str, objArr);
        }

        /* renamed from: e */
        public void mo60912e(Throwable th, String str, Object... objArr) {
            prepareLog(6, th, str, objArr);
        }

        /* renamed from: e */
        public void mo60911e(Throwable th) {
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

        /* access modifiers changed from: protected */
        public boolean isLoggable(String str, int i) {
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
                        str = str + "\n" + getStackTraceString(th);
                    }
                } else if (th != null) {
                    str = getStackTraceString(th);
                } else {
                    return;
                }
                log(i, tag, str, th);
            }
        }

        /* access modifiers changed from: protected */
        public String formatMessage(String str, Object[] objArr) {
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
}
