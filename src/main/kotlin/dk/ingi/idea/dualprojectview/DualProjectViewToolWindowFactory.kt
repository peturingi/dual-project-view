package dk.ingi.idea.dualprojectview

import com.intellij.icons.AllIcons
import com.intellij.openapi.actionSystem.UiDataProvider
import com.intellij.openapi.project.DumbAware
import com.intellij.openapi.project.Project
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import com.intellij.ui.content.ContentFactory
import javax.swing.Icon

class DualProjectViewToolWindowFactory : ToolWindowFactory, DumbAware {
    override fun createToolWindowContent(project: Project, toolWindow: ToolWindow) {
        val pane = DualProjectViewPane(project)
        val component = pane.createComponent()
        val wrapped = UiDataProvider.wrapComponent(component) { sink -> pane.uiDataSnapshot(sink) }
        val content = ContentFactory.getInstance().createContent(wrapped, null, false)
        toolWindow.contentManager.addContent(content)
    }

    override val icon: Icon
        get() = AllIcons.Toolwindows.ToolWindowProject
}
