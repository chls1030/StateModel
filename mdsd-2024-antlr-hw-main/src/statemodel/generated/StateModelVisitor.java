// Generated from C:/Users/86187/Desktop/StateModel/mdsd-2024-antlr-hw-main/src/statemodel/StateModel.g4 by ANTLR 4.13.2
package statemodel.generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link StateModelParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface StateModelVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link StateModelParser#model}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModel(StateModelParser.ModelContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#statesBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatesBlock(StateModelParser.StatesBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#stateDef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStateDef(StateModelParser.StateDefContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#transitionsBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTransitionsBlock(StateModelParser.TransitionsBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#schemeDef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSchemeDef(StateModelParser.SchemeDefContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#transitionDef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTransitionDef(StateModelParser.TransitionDefContext ctx);
}