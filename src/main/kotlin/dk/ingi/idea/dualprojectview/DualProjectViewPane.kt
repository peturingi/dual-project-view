package dk.ingi.idea.dualprojectview

import com.intellij.icons.AllIcons
import com.intellij.ide.SelectInTarget
import com.intellij.ide.projectView.ProjectView
import com.intellij.ide.projectView.ProjectViewSettings
import com.intellij.ide.projectView.ViewSettings
import com.intellij.ide.projectView.impl.AbstractProjectViewPaneWithAsyncSupport
import com.intellij.ide.projectView.impl.ProjectAbstractTreeStructureBase
import com.intellij.ide.projectView.impl.ProjectTreeStructure
import com.intellij.ide.projectView.impl.ProjectViewTree
import com.intellij.ide.projectView.impl.nodes.ProjectViewProjectNode
import com.intellij.ide.util.treeView.AbstractTreeNode
import com.intellij.openapi.project.Project
import javax.swing.Icon
import javax.swing.tree.DefaultTreeModel

class DualProjectViewPane(project: Project) : AbstractProjectViewPaneWithAsyncSupport(project) {

    companion object {
        const val ID = "DualProjectPane"
    }

    override fun getTitle(): String = "Project Explorer"

    override fun getId(): String = ID

    override fun getIcon(): Icon = AllIcons.Toolwindows.ToolWindowProject

    override fun getWeight(): Int = 100

    override fun createSelectInTarget(): SelectInTarget {
        throw UnsupportedOperationException("DualProjectViewPane does not support Select In")
    }

    override fun isFileNestingEnabled(): Boolean = true

    override fun createStructure(): ProjectAbstractTreeStructureBase {
        return DualProjectViewTreeStructure()
    }

    override fun createTree(treeModel: DefaultTreeModel): ProjectViewTree {
        return ProjectViewTree(treeModel)
    }

    private inner class DualProjectViewTreeStructure :
        ProjectTreeStructure(myProject, ProjectViewPaneId),
        ProjectViewSettings {

        override fun createRoot(project: Project, settings: ViewSettings): AbstractTreeNode<*> {
            return ProjectViewProjectNode(project, settings)
        }

        override fun isShowExcludedFiles(): Boolean {
            return ProjectView.getInstance(myProject).isShowExcludedFiles(ProjectViewPaneId)
        }

        override fun isShowLibraryContents(): Boolean = true

        override fun isUseFileNestingRules(): Boolean {
            return ProjectView.getInstance(myProject).isUseFileNestingRules(ProjectViewPaneId)
        }
    }
}

private const val ProjectViewPaneId = "ProjectPane"
