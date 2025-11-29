package com.alibaba.android.alpha;

import android.text.TextUtils;
import android.util.Xml;
import com.alibaba.android.alpha.Project.Builder;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

class ConfigParser {
    private static final String ATTRIBUTE_EXECUTE_PRIORITY = "executePriority";
    private static final String ATTRIBUTE_PROCESS_NAME = "process";
    private static final String ATTRIBUTE_PROJECT_MODE = "mode";
    private static final String ATTRIBUTE_TASK_CLASS = "class";
    private static final String ATTRIBUTE_TASK_NAME = "name";
    private static final String ATTRIBUTE_TASK_PREDECESSOR = "predecessor";
    private static final String ATTRIBUTE_THREAD_PRIORITY = "threadPriority";
    private static final String MODE_ALL_PROCESS = "allProcess";
    private static final String MODE_MAIN_PROCESS = "mainProcess";
    private static final String MODE_SECONDARY_PROCESS = "secondaryProcess";
    private static final String PREDECESSOR_DIVIDER = ",";
    private static final String TAG_PROJECT = "project";
    private static final String TAG_PROJECTS = "projects";
    private static final String TAG_TASK = "task";

    public static class ProjectInfo {
        public int mode = 3;
        public String processName;
        public Task project;

        public ProjectInfo(Task task, int i, String str) {
            this.project = task;
            this.mode = i;
            this.processName = str;
        }
    }

    private static class TaskBundle {
        public int mode = 3;
        public String processName = "";
        public List<TaskInfo> taskList = new ArrayList();

        public TaskBundle(int i, String str, List<TaskInfo> list) {
            this.mode = i;
            this.processName = str;
            this.taskList = list;
        }
    }

    private static class TaskInfo {
        public int executePriority = 0;
        public String id;
        public String path;
        public List<String> predecessorList = new ArrayList();
        public int threadPriority = 0;

        public TaskInfo(String str, String str2) {
            this.id = str;
            this.path = str2;
        }

        public void addPredecessors(List<String> list) {
            this.predecessorList.addAll(list);
        }

        public boolean isFirst() {
            return this.predecessorList.isEmpty();
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TaskInfo ");
            stringBuilder.append("id: ");
            stringBuilder.append(this.id);
            return stringBuilder.toString();
        }
    }

    ConfigParser() {
    }

    public List<ProjectInfo> parse(InputStream inputStream) {
        try {
            XmlPullParser newPullParser = Xml.newPullParser();
            newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            newPullParser.setInput(inputStream, null);
            newPullParser.nextTag();
            InputStream<TaskBundle> readProjects = readProjects(newPullParser);
            List<ProjectInfo> arrayList = new ArrayList();
            for (TaskBundle createProject : readProjects) {
                arrayList.add(createProject(createProject));
            }
            return arrayList;
        } catch (InputStream inputStream2) {
            AlphaLog.w(inputStream2);
            return null;
        } catch (InputStream inputStream22) {
            AlphaLog.w(inputStream22);
            return null;
        } catch (InputStream inputStream222) {
            AlphaLog.w(inputStream222);
            return null;
        }
    }

    private List<TaskBundle> readProjects(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        List<TaskBundle> arrayList = new ArrayList();
        xmlPullParser.require(2, null, TAG_PROJECTS);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (TAG_PROJECT.equals(xmlPullParser.getName())) {
                    arrayList.add(readProject(xmlPullParser));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        return arrayList;
    }

    private TaskBundle readProject(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        xmlPullParser.require(2, null, TAG_PROJECT);
        List arrayList = new ArrayList();
        int readMode = readMode(xmlPullParser);
        String attributeValue = xmlPullParser.getAttributeValue(null, "process");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (TAG_TASK.equals(xmlPullParser.getName())) {
                    arrayList.add(readTask(xmlPullParser));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        return new TaskBundle(readMode, attributeValue, arrayList);
    }

    private TaskInfo readTask(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        String str = TAG_TASK;
        xmlPullParser.require(2, null, str);
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        Object attributeValue2 = xmlPullParser.getAttributeValue(null, "class");
        Object attributeValue3 = xmlPullParser.getAttributeValue(null, ATTRIBUTE_TASK_PREDECESSOR);
        Object attributeValue4 = xmlPullParser.getAttributeValue(null, ATTRIBUTE_THREAD_PRIORITY);
        Object attributeValue5 = xmlPullParser.getAttributeValue(null, ATTRIBUTE_EXECUTE_PRIORITY);
        if (TextUtils.isEmpty(attributeValue)) {
            throw new RuntimeException("Task name is not set.");
        } else if (TextUtils.isEmpty(attributeValue2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The path of task : ");
            stringBuilder.append(attributeValue);
            stringBuilder.append(" is not set.");
            throw new RuntimeException(stringBuilder.toString());
        } else {
            TaskInfo taskInfo = new TaskInfo(attributeValue, attributeValue2);
            if (!TextUtils.isEmpty(attributeValue3)) {
                taskInfo.addPredecessors(parsePredecessorId(attributeValue3));
            }
            if (!TextUtils.isEmpty(attributeValue4)) {
                taskInfo.threadPriority = Integer.parseInt(attributeValue4);
            }
            if (!TextUtils.isEmpty(attributeValue5)) {
                taskInfo.executePriority = Integer.parseInt(attributeValue5);
            }
            xmlPullParser.nextTag();
            xmlPullParser.require(3, null, str);
            return taskInfo;
        }
    }

    private List<String> parsePredecessorId(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Arrays.asList(TextUtils.split(str.replace(ConstantUtils.PLACEHOLDER_STR_ONE, ""), PREDECESSOR_DIVIDER));
    }

    private int readMode(XmlPullParser xmlPullParser) {
        xmlPullParser = xmlPullParser.getAttributeValue(null, ATTRIBUTE_PROJECT_MODE);
        if (MODE_ALL_PROCESS.equals(xmlPullParser)) {
            return 3;
        }
        if (MODE_MAIN_PROCESS.equals(xmlPullParser)) {
            return 1;
        }
        if (MODE_SECONDARY_PROCESS.equals(xmlPullParser) != null) {
            return 2;
        }
        return 3;
    }

    private void skip(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == 2) {
            int i = 1;
            while (i != 0) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    i++;
                } else if (next == 3) {
                    i--;
                }
            }
            return;
        }
        throw new IllegalStateException();
    }

    private ProjectInfo createProject(TaskBundle taskBundle) {
        Exception e;
        StringBuilder stringBuilder;
        Exception exception;
        List<TaskInfo> list = taskBundle.taskList;
        HashMap hashMap = new HashMap();
        for (TaskInfo taskInfo : list) {
            Object obj;
            try {
                obj = (Task) Class.forName(taskInfo.path).newInstance();
                try {
                    obj.setName(taskInfo.id);
                    if (taskInfo.threadPriority != 0) {
                        obj.setThreadPriority(taskInfo.threadPriority);
                    }
                    if (taskInfo.executePriority != 0) {
                        obj.setExecutePriority(taskInfo.executePriority);
                    }
                } catch (ClassNotFoundException e2) {
                    e = e2;
                    AlphaLog.w(e);
                    if (obj != null) {
                        hashMap.put(taskInfo.id, obj);
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Can not reflect Task: ");
                        stringBuilder.append(taskInfo.path);
                        throw new RuntimeException(stringBuilder.toString());
                    }
                } catch (InstantiationException e3) {
                    e = e3;
                    AlphaLog.w(e);
                    if (obj != null) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Can not reflect Task: ");
                        stringBuilder.append(taskInfo.path);
                        throw new RuntimeException(stringBuilder.toString());
                    }
                    hashMap.put(taskInfo.id, obj);
                } catch (IllegalAccessException e4) {
                    e = e4;
                    AlphaLog.w(e);
                    if (obj != null) {
                        hashMap.put(taskInfo.id, obj);
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Can not reflect Task: ");
                        stringBuilder.append(taskInfo.path);
                        throw new RuntimeException(stringBuilder.toString());
                    }
                }
            } catch (Exception e5) {
                exception = e5;
                obj = null;
                e = exception;
                AlphaLog.w(e);
                if (obj != null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Can not reflect Task: ");
                    stringBuilder.append(taskInfo.path);
                    throw new RuntimeException(stringBuilder.toString());
                }
                hashMap.put(taskInfo.id, obj);
            } catch (Exception e52) {
                exception = e52;
                obj = null;
                e = exception;
                AlphaLog.w(e);
                if (obj != null) {
                    hashMap.put(taskInfo.id, obj);
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Can not reflect Task: ");
                    stringBuilder.append(taskInfo.path);
                    throw new RuntimeException(stringBuilder.toString());
                }
            } catch (Exception e522) {
                exception = e522;
                obj = null;
                e = exception;
                AlphaLog.w(e);
                if (obj != null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Can not reflect Task: ");
                    stringBuilder.append(taskInfo.path);
                    throw new RuntimeException(stringBuilder.toString());
                }
                hashMap.put(taskInfo.id, obj);
            }
            if (obj != null) {
                hashMap.put(taskInfo.id, obj);
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Can not reflect Task: ");
                stringBuilder.append(taskInfo.path);
                throw new RuntimeException(stringBuilder.toString());
            }
        }
        Builder builder = new Builder();
        for (TaskInfo taskInfo2 : list) {
            builder.add((Task) hashMap.get(taskInfo2.id));
            List<String> list2 = taskInfo2.predecessorList;
            if (!list2.isEmpty()) {
                for (String str : list2) {
                    Task task = (Task) hashMap.get(str);
                    if (task != null) {
                        builder.after(task);
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("No such task: ");
                        stringBuilder.append(str);
                        throw new RuntimeException(stringBuilder.toString());
                    }
                }
                continue;
            }
        }
        return new ProjectInfo(builder.create(), taskBundle.mode, taskBundle.processName);
    }
}
