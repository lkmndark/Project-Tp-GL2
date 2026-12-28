package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Commande créée à partir d'un panier ; elle garde les articles et les montants. */

public class Commande {
	private final String reference;
	private final LocalDateTime dateCreation;
	private final List<ElementPanier> articles;
	private final double sousTotal;
	private final double fraisLivraison;
	private final double montantTotal;
	private final String modeLivraison;
	private String statut;

	
	public Commande(String reference, Panier panier) {
		if (panier == null || panier.getElements().isEmpty()) {
			throw new IllegalArgumentException("Impossible de créer une commande à partir d'un panier vide.");
		}
		this.reference = reference;
		this.dateCreation = LocalDateTime.now();
		this.articles = new ArrayList<>(panier.getElements());
		this.sousTotal = panier.getSousTotal();
		this.fraisLivraison = panier.getFraisLivraison();
		this.montantTotal = panier.getTotalGeneral();
		this.modeLivraison = panier.getStrategieLivraison().getNomStrategie();
		this.statut = "VALIDEE";
	}

	/** @return la référence */
	public String getReference() {
		return reference;
	}

	/** @return la date de création */
	public LocalDateTime getDateCreation() {
		return dateCreation;
	}

	/** @return les articles, non modifiables */
	public List<ElementPanier> getArticles() {
		return Collections.unmodifiableList(articles);
	}

	/** @return le sous-total */
	public double getSousTotal() {
		return sousTotal;
	}

	/** @return les frais de livraison */
	public double getFraisLivraison() {
		return fraisLivraison;
	}

	/** @return le montant total */
	public double getMontantTotal() {
		return montantTotal;
	}

	/** @return le nom du mode de livraison */
	public String getModeLivraison() {
		return modeLivraison;
	}

	/** @return le statut */
	public String getStatut() {
		return statut;
	}

	/** @param statut nouveau statut ; ignoré s'il est vide */
	public void setStatut(String statut) {
		if (statut != null && !statut.isBlank()) {
			this.statut = statut;
		}
	}

	@Override
	public String toString() {
		return "Commande [" + reference + "] | Statut: " + statut + " | Livraison: " + modeLivraison + " | Sous-total: "
				+ sousTotal + " | Frais: " + fraisLivraison + " | Total: " + montantTotal;
	}
}
